// sub_3171b0 at 0x3171b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3171b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_a0 = x30;
    stack_8 = x29;
    x0 += 0xb24;
    sub_349f00(x0, xzr, xzr, xzr, 13);
    while (true) {
        w5 = *(uint64_t*)0x6e6600;
        if (w5 != 1) {
            break;
        } else {
            w5 = *(uint64_t*)0x6bcab0;
            w6 = *(uint64_t*)0x6bcaa0;
            if (w6 != w5) {
                x0 = xzr;
            } else {
                x5 += 0x820;
                x5 = *(uint64_t*)0x6bc820;
                if (x5 != 0) {
                    x0 = 1;
                } else {
                    x5 += 0xa98;
                    w5 = *(uint64_t*)0x6bca98;
                    x6 += 0xa9c;
                    w6 = *(uint64_t*)0x6bca9c;
                    if (w6 > w5 /* unsigned */) {
                        x0 = 1;
                    } else {
                        x27 += 0x9d8;
                        x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
                        x0 = xzr;
                        while (true) {
                            if (x0 >= x6) {
                                break;
                            } else {
                                x7 = x5 + (x0 << 2);
                                w7 = *(void*)(x7);
                                if (w7 == 0) {
                                    x0 += 1;
                                    continue;
                                } else {
                                    break;
                                }
                                break;
                            }
                            break;
                        }
                        if (/* Ge */ flags) {
                            x0 = xzr;
                        } else {
                            x0 = 1;
                        }
                    }
                }
                x0 ^= 1;
            }
            if (((w0 >> 0) & 1) == 0) {
                break;
            } else {
                x0 += 0x37c;
                sub_349f00(x0, xzr, xzr, xzr, 13);
                x5 = 1;
                *(uint64_t*)0x6bcb80 = w5;
                *(uint64_t*)0x6e6608 = wzr;
                x5 = &sub_317720;
                stack_80 = x5;
                x5 = 0x20;
                stack_88 = w5;
                x5 += 0x68;
                stack_90 = x5;
                x5 = sp + 0x80;
                sub_3699f0(x0, x1, x2, x3, x4, x5);
                w5 = *(uint64_t*)0x6e6608;
                if (w5 == 0) {
                    while (true) {
                        x0 += 0x5f0;
                        w0 = *(uint64_t*)0x6e65f0;
                        __asm("ubfx x0, x0, #0x0, #0x8");
                        if (w0 == 0) break;
                    }
                    sub_36c7b0();
                    x0 = stack_8;
                    stack_38 = x0;
                    *(uint64_t*)0x6bcbc8 = x0;
                    x1 = *(void*)(x28 + 0x30);
                    x2 = 5;
                    *(void*)(x1 + 0x100) = x2;
                    w2 = *(uint64_t*)0x6e6aa0;
                    if (w2 != 0) {
                        sub_36bbc0(x0, x1, *(void*)(x1 + 0xf8));
                        *(void*)(x25) = x2;
                    }
                    x0 = "OC-normal-class0-cameratarget\t/cpusetkswapd0displaychunked.rodataSurfacedevfreqgpubusy0-1,5-6pid < 1balancestandby_zygot...";
                    *(void*)(x1 + 0xf8) = x0;
                    stack_40 = wzr;
                    stack_48 = xzr;
                    stack_50[0] = xzr; stack_50[1] = xzr;
                    x0 = &sub_3176d0;
                    x1 = sp + 0x40;
                    stack_70[0] = x0; stack_70[1] = x1;
                    x0 = sp + 0x70;
                    sub_3699f0(x0);
                    x0 = stack_58;
                    x1 = *(uint64_t*)0x6bcc10;
                    x1 += x0;
                    *(uint64_t*)0x6bcc10 = x1;
                    x1 = *(uint64_t*)0x6bcc18;
                    x0 = x1 + x0;
                    *(uint64_t*)0x6bcc18 = x0;
                    stack_37 = wzr;
                    x0 = &sub_317620;
                    x1 = sp + 0x37;
                    stack_60[0] = x0; stack_60[1] = x1;
                    x0 = sp + 0x60;
                    sub_3699f0(x0);
                    w0 = stack_37;
                    if (((w0 >> 0) & 1) != 0) {
label_31742c:
                        x0 = 1;
                        *(uint64_t*)0x6e65f1 = w0;
label_317448:
                        x0 = *(void*)(x28 + 0x30);
                        *(void*)(x0 + 0x100) = xzr;
                        w1 = *(uint64_t*)0x6e6aa0;
                        if (w1 != 0) {
                            sub_36bbc0(x0, *(void*)(x0 + 0xf8));
                            *(void*)(x25) = x1;
                        }
                        *(void*)(x0 + 0xf8) = xzr;
                        x0 = &sub_317560;
                        x1 = sp + 0x40;
                        stack_70[0] = x0; stack_70[1] = x1;
                        x0 = sp + 0x70;
                        sub_3699f0(x0);
                        x0 += 0x37c;
                        sub_34a270(x0, xzr, xzr);
                        continue;
                    } else {
                        w1 = *(uint64_t*)0x6bcae1;
                        if (((w1 >> 0) & 1) == 0) {
                            goto label_317490;
                        } else {
                            w1 = *(uint64_t*)0x6bcae2;
                            if (((w1 >> 0) & 1) != 0) {
                                goto label_317490;
                            } else {
                                if (((w0 >> 0) & 1) == 0) {
                                    x0 = sub_317a70();
                                    *(uint64_t*)0x6bcae2 = w0;
                                } else {
                                    goto label_31742c;
                                }
                                goto label_317448;
                            }
                        }
                    }
                } else {
                    x0 += 0x37c;
                    sub_34a270(x0, xzr, xzr);
                    continue;
                }
            }
        }
    }
    x0 += 0xb24;
    sub_34a270(x0, xzr, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_317490:
    sub_34f910();
    x0 += 0x604;
    *(uint64_t*)0x6e6604 = wzr;
    x0 += 0xe00;
    sub_319b40(x0, xzr, stack_38);
    sub_31bd40();
    *(uint64_t*)0x6bcb80 = wzr;
    sub_329850();
    x0 += 0xb24;
    sub_34a270(x0, xzr, xzr);
    sub_344c30(1);
    x0 += 0x960;
    sub_320110(x0, stack_38, *(uint64_t*)0x6e6630, *(uint64_t*)0x6bcb38);
    x1 = stack_48[0]; x2 = stack_48[1];
    sub_317c20(stack_40, x1, x2, stack_58);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

