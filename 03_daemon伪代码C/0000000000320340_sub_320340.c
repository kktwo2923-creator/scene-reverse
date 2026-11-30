// sub_320340 at 0x320340, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_320340()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3204f8:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    sub_3652d0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x1 = x0 + 0xe8;
    x2 = x0 + 0xf0;
    x1 = *(void*)(x1);
    x2 = *(void*)(x2);
    if (x1 > 0) {
label_32038c:
        x1 += 0x5f0;
        w1 = *(uint64_t*)0x6be5f0;
        if (w1 == 0) {
label_3203bc:
            if (/* Le */ flags) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x1 = *(uint64_t*)0x6e6630;
                if (w1 <= 1) {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x0 = x28;
                    if (x0 == 0) {
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x1 = *(void*)(x0 + 0x30);
                        if (x1 == 0) {
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            x1 = *(void*)(x1 + 0xd0);
                            if (x1 == 0) {
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                x1 = *(void*)(x1);
                                stack_1c = w1;
                                x0 = xzr;
                                while (true) {
                                    if (x0 >= 5) {
                                        goto label_3204e4;
                                    } else {
                                        x2 = *(uint64_t*)0x6e6630;
                                        x2 -= 1;
                                        x3 = *(void*)(x28 + 0x30);
                                        x4 = *(void*)(x3 + 0x668);
                                        x5 = 0x5f89e29b87429bd1;
                                        x4 -= x5;
                                        x5 = -0x18fc812e5f4bd725;
                                        x5 ^= x4;
                                        __asm("umulh x6, x4, x5");
                                        x5 = x4 * x5;
                                        x5 ^= x6;
                                        __asm("umull x2, w5, w2");
                                        __asm("lsr x2, x2, #0x20");
                                        *(void*)(x3 + 0x668) = x4;
                                        if (w1 <= w2) {
                                            x2 += 1;
                                        }
                                        x27 += 0x6d0;
                                        x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
                                        __asm("sxtw x2, w2");
                                        if (x2 >= x4 /* unsigned */) {
                                            goto label_3204f0;
                                        } else {
                                            x2 = *(void*)(x3 + (x2 << 3));
                                            w3 = *(void*)(x2 + 4);
                                            if (w3 != 1) {
label_320428:
                                                x0 += 1;
                                                continue;
                                            } else {
                                                stack_20 = x0;
                                                x0 = sub_344790(x2);
                                                if (((w0 >> 0) & 1) != 0) {
                                                    break;
                                                } else {
                                                    x0 = stack_20;
                                                    x1 = stack_1c;
                                                    goto label_320428;
                                                }
                                            }
                                        }
                                    }
                                }
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            }
                        }
                    }
                }
            }
        } else {
            x1 += 0x5f4;
            w1 = *(uint64_t*)0x6be5f4;
            if (w1 != 0) {
                goto label_3203bc;
            } else {
                sub_3652d0();
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    } else {
        __asm("lsr x3, x2, #0x20");
        if (w2 >= w3) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            goto label_32038c;
        }
    }
label_3204e4:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3204f0:
    sub_36bea0();
    goto label_3204f8;
}

