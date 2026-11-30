// sub_355be0 at 0x355be0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355be0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8)[0]; x2 = *(void*)(x26 + 8)[1];
    stack_18 = x2;
    stack_50 = x1;
    while (true) {
        x3 = *(void*)(x1);
        if (x3 == 0) {
            break;
        } else {
            x3 = *(void*)(x1);
            x0 = x1;
            while (true) {
                if (x3 == 0) {
                    break;
                } else {
                    x4 = x3 + 0x320;
                    w4 = *(void*)(x4);
                    __asm("ubfx x4, x4, #0x0, #0x8");
                    if (w4 == 0) {
                        stack_40 = x3;
                        stack_38 = x1;
                        x1 = x3 + 0x328;
                        x2 &= 1;
                        x1 += (x2 << 4);
                        x0 += 0xbc0;
                        sub_30b8d0(x0, x1);
                        x1 = stack_48;
                        x2 = *(void*)(x1)[0]; x3 = *(void*)(x1)[1];
                        stack_28[0] = x2; stack_28[1] = x3;
                        x0 = xzr;
                        while (true) {
                            if (x0 >= 2) {
                                break;
                            } else {
                                x2 = sp + 0x28;
                                x3 = *(void*)(x2 + (x0 << 3));
                                if (x3 != 0) {
                                    stack_20 = x0;
                                    sub_358220(x3, stack_18);
                                    x2 = stack_20;
                                    x3 = stack_48;
                                    *(void*)(x3 + (x2 << 3)) = xzr;
                                    x0 = x2;
                                    x1 = x3;
                                    x2 = sp + 0x28;
                                }
                                x0 += 1;
                                continue;
                            }
                            break;
                        }
                        x0 += 0xbc0;
                        sub_30bda0();
                        x1 = stack_38;
                        x27 = *(void*)(x1);
                        x2 = stack_40;
                        x3 = *(void*)(x2 + 0x348);
                        w4 = *(uint64_t*)0x6e5aa0;
                        if (w4 != 0) {
                            sub_36bbe0(x0, x1, x2, x3, *(void*)(x1), *(void*)(x2 + 0x348));
                            *(void*)(x25) = x3;
                            *(void*)(x25 + 8)[0] = x4; *(void*)(x25 + 8)[1] = x5;
                        }
                        *(void*)(x1) = x3;
                        *(void*)(x2 + 0x348) = xzr;
                        x3 = *(void*)(x1);
                        x0 = stack_50;
                        x2 = stack_18;
                        continue;
                    } else {
                        x1 = x3 + 0x348;
                        x3 = *(void*)(x3 + 0x348);
                        continue;
                    }
                }
                break;
            }
            x1 = *(void*)(x0);
            if (x1 != 0) {
                sub_36ccf0();
                x0 = stack_50;
                x2 = stack_18;
            }
            x1 = x0;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

