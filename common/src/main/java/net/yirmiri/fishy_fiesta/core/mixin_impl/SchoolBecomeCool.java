package net.yirmiri.fishy_fiesta.core.mixin_impl;

public interface SchoolBecomeCool {
    default int fishyfiesta$getTilt() { return 60; }
    float fishyfiesta$getPitch(float partialTicks);
}
