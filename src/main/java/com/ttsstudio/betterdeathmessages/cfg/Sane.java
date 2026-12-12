package com.ttsstudio.betterdeathmessages.cfg;

import java.util.List;

final class Sane {
    private Sane() {}

    static float volume(double v) { return Double.isNaN(v) ? 1f : (float) Math.max(0.0, Math.min(v, 10.0)); }

    static float pitch(double v) { return Double.isNaN(v) ? 1f : (float) Math.max(0.5, Math.min(v, 2.0)); }

    static int soundRadius(int r) { return Math.max(0, Math.min(r, 1024)); }

    static List<Integer> thresholds(List<Integer> in) {
        return in.stream().filter(i -> i != null && i > 0).distinct().sorted().toList();
    }
}
