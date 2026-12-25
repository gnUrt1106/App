package com.xuannguyen.cmtoppo.core;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashTiming {
    public final ArrayList fractions;
    public long lastAdvance;
    public double readSpeed;
    public long sampledAt;
    public float sampledFraction;
    public long sampledMillis;
    public double speed;
    public int step = -1;
    public final ArrayList work;
    public double writeSpeed;

    public FlashTiming(ArrayList arrayList) {
        this.work = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.fractions = arrayList2;
    }

    public final float getProgress() {
        ArrayList arrayList = this.work;
        Iterator it = UnsignedKt.getIndices(arrayList).iterator();
        double d = 0.0d;
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            int iNextInt = intProgressionIterator.nextInt();
            double dDoubleValue = ((Number) arrayList.get(iNextInt)).doubleValue();
            Float f = (Float) this.fractions.get(iNextInt);
            float fFloatValue = f != null ? f.floatValue() : 0.0f;
            float f2 = iNextInt < this.step ? 1.0f : 0.99f;
            if (fFloatValue > f2) {
                fFloatValue = f2;
            }
            d += dDoubleValue * ((double) fFloatValue);
        }
        int size = arrayList.size();
        long jLongValue = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jLongValue += ((Number) obj).longValue();
        }
        if (jLongValue < 1) {
            jLongValue = 1;
        }
        return (float) (d / jLongValue);
    }

    public final ArrayList remaining(long j) {
        double dDoubleValue;
        ArrayList arrayList = this.work;
        IntRange indices = UnsignedKt.getIndices(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(indices));
        Iterator it = indices.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                return arrayList2;
            }
            int iNextInt = intProgressionIterator.nextInt();
            int i = this.step;
            Long lValueOf = null;
            if (i >= 0) {
                if (iNextInt < i) {
                    lValueOf = 0L;
                } else if (j - this.lastAdvance <= 30000) {
                    if (iNextInt == 2) {
                        double d = this.writeSpeed;
                        Double dValueOf = Double.valueOf(d);
                        if (d <= 0.0d) {
                            dValueOf = null;
                        }
                        dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : this.readSpeed / 2.0d;
                    } else {
                        dDoubleValue = this.readSpeed;
                    }
                    if (iNextInt == this.step && this.sampledMillis >= 10000) {
                        dDoubleValue = this.speed;
                    }
                    if (dDoubleValue > 0.0d) {
                        float fFloatValue = ((Number) arrayList.get(iNextInt)).floatValue();
                        Float f = (Float) this.fractions.get(iNextInt);
                        float fFloatValue2 = f != null ? f.floatValue() : 0.0f;
                        if (fFloatValue2 > 0.99f) {
                            fFloatValue2 = 0.99f;
                        }
                        long jCeil = (long) Math.ceil((((double) ((1.0f - fFloatValue2) * fFloatValue)) / dDoubleValue) / 1000.0d);
                        if (jCeil < 1) {
                            jCeil = 1;
                        }
                        lValueOf = Long.valueOf(jCeil);
                    }
                }
            }
            arrayList2.add(lValueOf);
        }
    }

    public final void update(int i, Float f, long j) {
        int i2;
        if (i >= 0) {
            ArrayList arrayList = this.work;
            if (i >= arrayList.size() || i < (i2 = this.step)) {
                return;
            }
            ArrayList arrayList2 = this.fractions;
            if (i > i2) {
                for (int i3 = 0; i3 < i; i3++) {
                    arrayList2.set(i3, Float.valueOf(1.0f));
                }
                this.step = i;
                this.sampledAt = j;
                this.lastAdvance = j;
                this.sampledFraction = f != null ? f.floatValue() : 0.0f;
                this.sampledMillis = 0L;
                this.speed = 0.0d;
            }
            if (f == null || Math.abs(f.floatValue()) > Float.MAX_VALUE) {
                return;
            }
            float fCoerceIn = UnsignedKt.coerceIn(f.floatValue(), 0.0f, 1.0f);
            Float f2 = (Float) arrayList2.get(this.step);
            if (fCoerceIn > (f2 != null ? f2.floatValue() : -1.0f)) {
                this.lastAdvance = j;
            }
            int i4 = this.step;
            Float f3 = (Float) arrayList2.get(i4);
            arrayList2.set(i4, Float.valueOf(Math.max(f3 != null ? f3.floatValue() : 0.0f, fCoerceIn)));
            long j2 = j - this.sampledAt;
            if (j2 < 5000 || fCoerceIn <= this.sampledFraction) {
                return;
            }
            double dDoubleValue = (((Number) arrayList.get(this.step)).doubleValue() * ((double) (fCoerceIn - this.sampledFraction))) / j2;
            double d = this.speed;
            if (d != 0.0d) {
                dDoubleValue = (dDoubleValue * 0.25d) + (d * 0.75d);
            }
            this.speed = dDoubleValue;
            long j3 = this.sampledMillis + j2;
            this.sampledMillis = j3;
            if (j3 >= 10000) {
                if (this.step == 2) {
                    this.writeSpeed = dDoubleValue;
                } else {
                    this.readSpeed = dDoubleValue;
                }
            }
            this.sampledAt = j;
            this.sampledFraction = fCoerceIn;
        }
    }
}
