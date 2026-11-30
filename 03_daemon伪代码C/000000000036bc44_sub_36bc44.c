// sub_36bc44 at 0x36bc44, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36bc44(int64_t x0, int64_t x1, int64_t x2, int64_t x3, int64_t x4, int64_t x5, int64_t x6, int64_t x7)
{
    stack_f0[0] = x27; stack_f0[1] = x28;
    stack_e0[0] = x25; stack_e0[1] = x26;
    stack_d0[0] = x23; stack_d0[1] = x24;
    stack_c0[0] = x21; stack_c0[1] = x22;
    stack_b0[0] = x19; stack_b0[1] = x20;
    stack_a0[0] = x16; stack_a0[1] = x17;
    stack_90[0] = x14; stack_90[1] = x15;
    stack_80[0] = x12; stack_80[1] = x13;
    stack_70[0] = x10; stack_70[1] = x11;
    stack_60[0] = x8; stack_60[1] = x9;
    stack_50[0] = x6; stack_50[1] = x7;
    stack_40[0] = x4; stack_40[1] = x5;
    stack_30[0] = x2; stack_30[1] = x3;
    stack_20[0] = x0; stack_20[1] = x1;
    stack_8 = x30;
    sub_36d230();
    x0 = stack_10;
    if (x0 == 0) {
        x0 = stack_100;
        if (x0 > 0x20) {
            if (x0 > 0x40) {
                if (x0 > 0x80) {
                    if (x0 > 0x100) {
                        if (x0 > 0x200) {
                            if (x0 > 0x400) {
                                if (x0 > 0x800) {
                                    if (x0 > 0x1000) {
                                        if (x0 > 0x2000) {
                                            if (x0 > 0x4000) {
                                                if (x0 > 0x8000) {
                                                    if (x0 > 0x10000) {
                                                        x0 = "call frame too large";
                                                        stack_8 = x0;
                                                        x0 = 0x14;
                                                        stack_10 = x0;
                                                        x20 = 8;
                                                        __debugbreak();
                                                    } else {
                                                        x0 = &sub_3697c0;
                                                        sub_36d260(x0);
                                                        x20 = 16;
                                                        __debugbreak();
                                                    }
                                                } else {
                                                    x0 = &sub_369760;
                                                    sub_36d260(x0);
                                                    x20 = 16;
                                                    __debugbreak();
                                                }
                                            } else {
                                                x0 = &sub_369700;
                                                sub_36d260(x0);
                                                x20 = 16;
                                                __debugbreak();
                                            }
                                        } else {
                                            x0 = &sub_3696a0;
                                            sub_36d260(x0);
                                            x20 = 16;
                                            __debugbreak();
                                        }
                                    } else {
                                        x0 = &sub_369640;
                                        sub_36d260(x0);
                                        x20 = 16;
                                        __debugbreak();
                                    }
                                } else {
                                    x0 = &sub_3695f0;
                                    sub_36d260(x0);
                                    x20 = 16;
                                    __debugbreak();
                                }
                            } else {
                                x0 = &sub_3695a0;
                                sub_36d260(x0);
                                x20 = 16;
                                __debugbreak();
                            }
                        } else {
                            x0 = &sub_369550;
                            sub_36d260(x0);
                            x20 = 16;
                            __debugbreak();
                        }
                    } else {
                        x0 = &sub_369500;
                        sub_36d260(x0);
                        x20 = 16;
                        __debugbreak();
                    }
                } else {
                    x0 = &sub_3694b0;
                    sub_36d260(x0);
                    x20 = 16;
                    __debugbreak();
                }
            } else {
                x0 = &sub_369480;
                sub_36d260(x0);
                x20 = 16;
                __debugbreak();
            }
        } else {
            x0 = &sub_369450;
            sub_36d260(x0);
            x20 = 16;
            __debugbreak();
        }
    } else {
        stack_8 = x0;
        x0 = stack_18;
        stack_10 = x0;
        x20 = 8;
        __debugbreak();
    }
}

