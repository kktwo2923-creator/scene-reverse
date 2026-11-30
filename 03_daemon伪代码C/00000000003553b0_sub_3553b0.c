// sub_3553b0 at 0x3553b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3553b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_355598:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 8)[0]; x3 = *(void*)(x0 + 8)[1];
    if (x1 >= x3) {
label_355580:
        sub_365130("rro.product.manufacturercom.tencent.mm:appbrand/mali0/dvfs_utilizationrsa1024min=0,cgocheck=01024 ~ 49151, default: /dat...", 0x15);
        goto label_355598;
    }
    __asm("lsl x4, x1, #0x2");
    x4 += 1;
    if (x3 <= x4) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 >= x3 /* unsigned */) {
label_35557c:
            sub_36bea0();
            goto label_355580;
        } else {
            x4 = x2 + (x1 << 4);
            x4 = *(void*)(x4)[0]; x5 = *(void*)(x4)[1];
            if (x5 <= 0) {
label_355568:
                sub_365130("rro.product.manufacturercom.tencent.mm:appbrand/mali0/dvfs_utilizationrsa1024min=0,cgocheck=01024 ~ 49151, default: /dat...", 0x15);
                goto label_35557c;
            } else {
                x0 = *(void*)(x0 + 0x18);
                while (true) {
                    __asm("lsl x6, x1, #0x2");
                    x7 = x6 + 1;
                    if (x3 <= x7) {
                        break;
                    } else {
                        x6 += 5;
                        __asm("csel x6, x3, x6, lt");
                        if (x6 > x0 /* unsigned */) {
                            goto label_355564;
                        } else {
                            if (x6 < x7 /* unsigned */) {
                                goto label_355560;
                            } else {
                                x8 = x0 - (x1 << 2);
                                x6 -= (x1 << 2);
                                x8 -= 1;
                                x8 = xzr - x8;
                                x7 &= ((int64_t)x8 >> 63);
                                x7 = x2 + (x7 << 4);
                                x6 -= 1;
                                x8 = x5;
                                x9 = x4;
                                x10 = xzr;
                                x11 = -1;
                                while (true) {
                                    if (x10 >= x6) {
                                        break;
                                    } else {
                                        x12 = x7;
                                        x7 = *(void*)(x7)[0]; x13 = *(void*)(x7)[1];
                                        if (x5 > x13) {
label_3554b0:
                                            x14 = x10 + (x1 << 2);
                                            x11 = x14 + 1;
                                            x5 = x13;
                                            x4 = x7;
                                        } else {
                                            if (!(/* Lt */ flags)) {
                                                w14 = *(void*)(x7 + 16);
                                                w15 = *(void*)(x4 + 16);
                                                if (w15 > w14 /* unsigned */) {
                                                    goto label_3554b0;
                                                }
                                            }
                                        }
                                        x7 = x12 + 16;
                                        x10 += 1;
                                        continue;
                                    }
                                    break;
                                }
                                if (((x11 >> 63) & 1) != 0) {
                                    goto label_35554c;
                                } else {
                                    if (x11 >= x3 /* unsigned */) {
                                        goto label_35555c;
                                    } else {
                                        x4 = x2 + (x11 << 4);
                                        x4 = *(void*)(x4)[0]; x5 = *(void*)(x4)[1];
                                        if (x1 >= x3 /* unsigned */) {
                                            goto label_355558;
                                        } else {
                                            x1 = x2 + (x1 << 4);
                                            *(void*)(x1 + 8) = x5;
                                            w5 = *(uint64_t*)0x6e6aa0;
                                            if (w5 != 0) {
                                                sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x1));
                                                *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x5;
                                            }
                                            *(void*)(x1) = x4;
                                            x4 = x9;
                                            x5 = x8;
                                            x1 = x11;
                                            continue;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
label_355504:
                if (x1 >= x3 /* unsigned */) {
                    sub_36bea0();
label_35554c:
                    x4 = x9;
                    x5 = x8;
                    goto label_355504;
                }
                x0 = x2 + (x1 << 4);
                x1 = *(void*)(x0);
                if (x1 != x4) {
                    *(void*)(x0 + 8) = x5;
                    w1 = *(uint64_t*)0x6e6aa0;
                    if (w1 != 0) {
                        sub_36bbd0(x0, *(void*)(x0));
                        *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x1;
                    }
                    *(void*)(x0) = x4;
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
label_355558:
    sub_36bea0();
label_35555c:
    sub_36bea0();
label_355560:
    sub_36bea0();
label_355564:
    sub_36bea0();
    goto label_355568;
}

