// sub_36c0b0 at 0x36c0b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
void sub_36c0b0(int64_t x2)
{
    if (x2 == 0) {
        return;
    } else {
        if (x2 <= 16) {
            x4 = x2 + x1;
            x5 = x2 + x0;
            if (x2 < 8) {
                if (((w2 >> 2) & 1) == 0) {
                    if (((w2 >> 1) & 1) == 0) {
                        w6 = *(void*)(x1);
                        *(void*)(x0) = w6;
                        return;
                    } else {
                        w6 = *(void*)(x1);
                        w7 = *(void*)(x4 - 2);
                        *(void*)(x0) = w6;
                        *(void*)(x5 - 2) = w7;
                        return;
                    }
                } else {
                    w6 = *(void*)(x1);
                    w7 = *(void*)(x4 - 4);
                    *(void*)(x0) = w6;
                    *(void*)(x5 - 4) = w7;
                    return;
                }
            } else {
                x6 = *(void*)(x1);
                x7 = *(void*)(x4 - 8);
                *(void*)(x0) = x6;
                *(void*)(x5 - 8) = x7;
                return;
            }
        } else {
            if (x2 > 0x80 /* unsigned */) {
                x4 = x2 + x1;
                x5 = x2 + x0;
                x7 = xzr;
                x8 = xzr;
                if (x2 >= 0x400) {
                    w6 = *(uint64_t*)0x6e65b1;
                    if (x6 != 0) {
                        x7 = x1;
                        x8 = x4;
                    } else {
                        x7 = x0;
                        x8 = x5;
                    }
                }
                x14 = x0 - x1;
                if (x14 == 0) {
                    return;
                } else {
                    if (x14 < x2 /* unsigned */) {
                        x12 = *(void*)(x4 - 16)[0]; x13 = *(void*)(x4 - 16)[1];
                        x14 = x8 & 15;
                        x4 -= x14;
                        x2 -= x14;
                        x6 = *(void*)(x4 - 16)[0]; x7 = *(void*)(x4 - 16)[1];
                        *(void*)(x5 - 16)[0] = x12; *(void*)(x5 - 16)[1] = x13;
                        x8 = *(void*)(x4 - 0x20)[0]; x9 = *(void*)(x4 - 0x20)[1];
                        x10 = *(void*)(x4 - 0x30)[0]; x11 = *(void*)(x4 - 0x30)[1];
                        x12 = *(void*)(x4 - 0x40)[0]; x13 = *(void*)(x4 - 0x40)[1];
                        x5 -= x14;
                        x2 -= 0x80;
                        if (x2 > 0 /* unsigned */) {
                            while (true) {
                                *(void*)(x5 - 16)[0] = x6; *(void*)(x5 - 16)[1] = x7;
                                x6 = *(void*)(x4 - 16)[0]; x7 = *(void*)(x4 - 16)[1];
                                *(void*)(x5 - 0x20)[0] = x8; *(void*)(x5 - 0x20)[1] = x9;
                                x8 = *(void*)(x4 - 0x20)[0]; x9 = *(void*)(x4 - 0x20)[1];
                                *(void*)(x5 - 0x30)[0] = x10; *(void*)(x5 - 0x30)[1] = x11;
                                x10 = *(void*)(x4 - 0x30)[0]; x11 = *(void*)(x4 - 0x30)[1];
                                *(void*)(x5 - 0x40)[0] = x12; *(void*)(x5 - 0x40)[1] = x13;
                                x12 = *(void*)(x4 - 0x40)[0]; x13 = *(void*)(x4 - 0x40)[1];
                                x2 -= 0x40;
                                if (x2 <= 0 /* unsigned */) break;
                            }
                        }
                        x2 = *(void*)(x1 + 0x30)[0]; x3 = *(void*)(x1 + 0x30)[1];
                        *(void*)(x5 - 16)[0] = x6; *(void*)(x5 - 16)[1] = x7;
                        x6 = *(void*)(x1 + 0x20)[0]; x7 = *(void*)(x1 + 0x20)[1];
                        *(void*)(x5 - 0x20)[0] = x8; *(void*)(x5 - 0x20)[1] = x9;
                        x8 = *(void*)(x1 + 16)[0]; x9 = *(void*)(x1 + 16)[1];
                        *(void*)(x5 - 0x30)[0] = x10; *(void*)(x5 - 0x30)[1] = x11;
                        x10 = *(void*)(x1)[0]; x11 = *(void*)(x1)[1];
                        *(void*)(x5 - 0x40)[0] = x12; *(void*)(x5 - 0x40)[1] = x13;
                        *(void*)(x0 + 0x30)[0] = x2; *(void*)(x0 + 0x30)[1] = x3;
                        *(void*)(x0 + 0x20)[0] = x6; *(void*)(x0 + 0x20)[1] = x7;
                        *(void*)(x0 + 16)[0] = x8; *(void*)(x0 + 16)[1] = x9;
                        *(void*)(x0)[0] = x10; *(void*)(x0)[1] = x11;
                        return;
                    } else {
                        x12 = *(void*)(x1)[0]; x13 = *(void*)(x1)[1];
                        x14 = x7 & 15;
                        x1 -= x14;
                        x3 = x0 - x14;
                        x2 += x14;
                        x6 = *(void*)(x1 + 16)[0]; x7 = *(void*)(x1 + 16)[1];
                        *(void*)(x0)[0] = x12; *(void*)(x0)[1] = x13;
                        x8 = *(void*)(x1 + 0x20)[0]; x9 = *(void*)(x1 + 0x20)[1];
                        x10 = *(void*)(x1 + 0x30)[0]; x11 = *(void*)(x1 + 0x30)[1];
                        x12 = *(void*)(x1 + 0x40)[0]; x13 = *(void*)(x1 + 0x40)[1];
                        x2 -= 0x90;
                        if (x2 > 0 /* unsigned */) {
                            while (true) {
                                *(void*)(x3 + 16)[0] = x6; *(void*)(x3 + 16)[1] = x7;
                                x6 = *(void*)(x1 + 16)[0]; x7 = *(void*)(x1 + 16)[1];
                                *(void*)(x3 + 0x20)[0] = x8; *(void*)(x3 + 0x20)[1] = x9;
                                x8 = *(void*)(x1 + 0x20)[0]; x9 = *(void*)(x1 + 0x20)[1];
                                *(void*)(x3 + 0x30)[0] = x10; *(void*)(x3 + 0x30)[1] = x11;
                                x10 = *(void*)(x1 + 0x30)[0]; x11 = *(void*)(x1 + 0x30)[1];
                                *(void*)(x3 + 0x40)[0] = x12; *(void*)(x3 + 0x40)[1] = x13;
                                x12 = *(void*)(x1 + 0x40)[0]; x13 = *(void*)(x1 + 0x40)[1];
                                x2 -= 0x40;
                                if (x2 <= 0 /* unsigned */) break;
                            }
                        }
                        x14 = *(void*)(x4 - 0x40)[0]; x15 = *(void*)(x4 - 0x40)[1];
                        *(void*)(x3 + 16)[0] = x6; *(void*)(x3 + 16)[1] = x7;
                        x6 = *(void*)(x4 - 0x30)[0]; x7 = *(void*)(x4 - 0x30)[1];
                        *(void*)(x3 + 0x20)[0] = x8; *(void*)(x3 + 0x20)[1] = x9;
                        x8 = *(void*)(x4 - 0x20)[0]; x9 = *(void*)(x4 - 0x20)[1];
                        *(void*)(x3 + 0x30)[0] = x10; *(void*)(x3 + 0x30)[1] = x11;
                        x10 = *(void*)(x4 - 16)[0]; x11 = *(void*)(x4 - 16)[1];
                        *(void*)(x3 + 0x40)[0] = x12; *(void*)(x3 + 0x40)[1] = x13;
                        *(void*)(x5 - 0x40)[0] = x14; *(void*)(x5 - 0x40)[1] = x15;
                        *(void*)(x5 - 0x30)[0] = x6; *(void*)(x5 - 0x30)[1] = x7;
                        *(void*)(x5 - 0x20)[0] = x8; *(void*)(x5 - 0x20)[1] = x9;
                        *(void*)(x5 - 16)[0] = x10; *(void*)(x5 - 16)[1] = x11;
                        return;
                    }
                }
            } else {
                if (x2 > 0x20 /* unsigned */) {
                    x4 = x2 + x1;
                    x5 = x2 + x0;
                    x6 = *(void*)(x1)[0]; x7 = *(void*)(x1)[1];
                    x8 = *(void*)(x1 + 16)[0]; x9 = *(void*)(x1 + 16)[1];
                    x10 = *(void*)(x4 - 0x20)[0]; x11 = *(void*)(x4 - 0x20)[1];
                    x12 = *(void*)(x4 - 16)[0]; x13 = *(void*)(x4 - 16)[1];
                    if (x2 > 0x40 /* unsigned */) {
                        x14 = *(void*)(x1 + 0x20)[0]; x15 = *(void*)(x1 + 0x20)[1];
                        x16 = *(void*)(x1 + 0x30)[0]; x17 = *(void*)(x1 + 0x30)[1];
                        if (x2 > 0x60 /* unsigned */) {
                            x2 = *(void*)(x4 - 0x40)[0]; x3 = *(void*)(x4 - 0x40)[1];
                            x1 = *(void*)(x4 - 0x30)[0]; x4 = *(void*)(x4 - 0x30)[1];
                            *(void*)(x5 - 0x40)[0] = x2; *(void*)(x5 - 0x40)[1] = x3;
                            *(void*)(x5 - 0x30)[0] = x1; *(void*)(x5 - 0x30)[1] = x4;
                        }
                        *(void*)(x0)[0] = x6; *(void*)(x0)[1] = x7;
                        *(void*)(x0 + 16)[0] = x8; *(void*)(x0 + 16)[1] = x9;
                        *(void*)(x0 + 0x20)[0] = x14; *(void*)(x0 + 0x20)[1] = x15;
                        *(void*)(x0 + 0x30)[0] = x16; *(void*)(x0 + 0x30)[1] = x17;
                        *(void*)(x5 - 0x20)[0] = x10; *(void*)(x5 - 0x20)[1] = x11;
                        *(void*)(x5 - 16)[0] = x12; *(void*)(x5 - 16)[1] = x13;
                        return;
                    } else {
                        *(void*)(x0)[0] = x6; *(void*)(x0)[1] = x7;
                        *(void*)(x0 + 16)[0] = x8; *(void*)(x0 + 16)[1] = x9;
                        *(void*)(x5 - 0x20)[0] = x10; *(void*)(x5 - 0x20)[1] = x11;
                        *(void*)(x5 - 16)[0] = x12; *(void*)(x5 - 16)[1] = x13;
                        return;
                    }
                } else {
                    x6 = *(void*)(x1)[0]; x7 = *(void*)(x1)[1];
                    x4 = x2 + x1;
                    x12 = *(void*)(x4 - 16)[0]; x13 = *(void*)(x4 - 16)[1];
                    *(void*)(x0)[0] = x6; *(void*)(x0)[1] = x7;
                    x5 = x2 + x0;
                    *(void*)(x5 - 16)[0] = x12; *(void*)(x5 - 16)[1] = x13;
                    return;
                }
            }
        }
    }
}

