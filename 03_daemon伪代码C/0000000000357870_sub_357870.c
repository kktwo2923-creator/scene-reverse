// sub_357870 at 0x357870, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357870()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x0 = sub_367bd0(*(void*)(x0 + 0x130), w1);
    if (x0 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w2 = *(void*)(x0 + 0x28);
        if (w2 == 0x11) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (w2 == 5) {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                if (w2 != 11) {
                    if (w2 != 0x12) {
                        if (w2 != 0x13) {
                            x2 = *(void*)(x0 + 4);
                            sub_352000(x1, x2);
                            if (x1 < 8) {
                                x1 = xzr;
                            } else {
                                x1 = *(void*)(x0);
                                x2 = 0x2e656d69746e7572;
                                __asm("cset x1, eq");
                            }
                            x0 = x1;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            w0 = stack_30;
                            if (((w0 >> 0) & 1) == 0) {
                                x1 = stack_28;
                                x1 += 0xdc;
                                w1 = *(void*)(x1);
                                __asm("ubfx x1, x1, #0x0, #0x8");
                                __asm("cset x0, eq");
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                x0 = xzr;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            }
                        }
                    } else {
                        w0 = stack_30;
                        if (((w0 >> 0) & 1) == 0) {
                            x1 += 0x5fc;
                            w1 = *(uint64_t*)0x6e55fc;
                            __asm("cset x0, eq");
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            x0 = xzr;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    }
                } else {
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
}

