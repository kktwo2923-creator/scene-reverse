// sub_30c6d0 at 0x30c6d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30c6d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_30cc00:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_30c94c:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = x0;
    stack_b8 = x2;
    stack_c0 = x3;
    x27 = *(void*)(x0);
    x6 = 0x10248;
    x6 = x0 + x6;
    x7 = 0x3ffffff;
    x7 += x1;
    x1 = x7 & -0x4000000;
    stack_40 = x1;
    if (x2 == x6) {
        x6 = 0x10250;
        x3 += 0xa78;
        x0 = sub_30e670(x6 + x0, x1, 0x4000000, x3, "heapnameheadsemalastfdmu", 4);
        if (x0 != 0) {
            x1 = stack_40;
label_30c774:
            stack_90 = x0;
            stack_70 = x1;
            x6 = x0;
            __asm("lsr x6, x6, #0x1a");
            while (true) {
                x7 = x0;
                x7 = x1 + x7;
                x7 -= 1;
                if (x6 > ((uint64_t)x7 >> 26) /* unsigned */) {
                    goto label_30c94c;
                } else {
                    stack_68 = x6;
                    x7 = stack_a8;
                    x27 = x7 + 0x10000;
                    x8 = *(void*)(x27 + 0x218);
                    if (x8 != 0) {
label_30c848:
                        x27 = *(void*)(x8);
                        if (x6 >= 0x400000 /* unsigned */) {
                            goto label_30c990;
                        } else {
                            x9 = *(void*)(x8 + (x6 << 3));
                            if (x9 != 0) {
                                goto label_30c980;
                            } else {
                                stack_78 = x8;
                                x6 = 0x10228;
                                x3 += 0xba0;
                                x0 = sub_30e670(x6 + x7, 0x11010, 8, x3, "", 13);
                                if (x0 != 0) {
label_30c8b0:
                                    x6 = stack_c0;
                                    x7 = *(void*)(x6 + 8)[0]; x8 = *(void*)(x6 + 8)[1];
                                    if (x7 != x8) {
label_30c92c:
                                        x7 = *(void*)(x6 + 8)[0]; x8 = *(void*)(x6 + 8)[1];
                                        x9 = x7 + 1;
                                        if (x8 < x9 /* unsigned */) {
                                            goto label_30c95c;
                                        } else {
                                            *(void*)(x6 + 8) = x9;
                                            if (x7 < x9 /* unsigned */) {
                                                x8 = *(void*)(x6);
                                                x9 = stack_68;
                                                *(void*)(x8 + (x7 << 3)) = x9;
                                                x7 = stack_78;
                                                x7 += (x9 << 3);
                                                *(void*)(x7) = x0;
                                                x7 = x9 + 1;
                                                x0 = stack_90;
                                                x1 = stack_70;
                                                x6 = x7;
                                                continue;
                                            } else {
                                                break;
                                            }
                                        }
                                    } else {
                                        stack_50 = x0;
                                        __asm("lsl x3, x8, #0x4");
                                        if (x3 == 0) {
                                            x3 = *(uint64_t*)0x6e5748;
                                        }
                                        stack_48 = x3;
                                        x2 += 0xba0;
                                        x0 = sub_30e2d0(x3, 8);
                                        if (x0 == 0) {
                                            goto label_30c960;
                                        } else {
                                            x6 = stack_c0;
                                            x1 = *(void*)(x6)[0]; x7 = *(void*)(x6)[1];
                                            *(void*)(x6) = x0;
                                            x8 = stack_48;
                                            __asm("lsr x8, x8, #0x3");
                                            *(void*)(x6 + 16) = x8;
                                            x8 = *(void*)(x6 + 8);
                                            __asm("csel x7, x7, x8, gt");
                                            if (x0 != x1) {
                                                __asm("lsl x2, x7, #0x3");
                                                sub_36c0b0();
                                                x6 = stack_c0;
                                            }
                                            x0 = stack_50;
                                            goto label_30c92c;
                                        }
                                    }
                                } else {
                                    x2 += 0xba0;
                                    x0 = sub_30e2d0(0x11010, 8);
                                    if (x0 == 0) {
                                        goto label_30c970;
                                    } else {
                                        goto label_30c8b0;
                                    }
                                }
                            }
                        }
                    } else {
                        x0 = sub_312f40(0x2000000, "exGOMEMLIMITpage allocBad varintatomicand8float64nanfloat32nanactive < 0unknown pcowner diedterminated/setgroupscomplex1...", 10);
                        if (x0 == 0) {
                            goto label_30c998;
                        } else {
                            stack_88 = x0;
                            x2 = stack_a8;
                            x27 = x2 + 0x10000;
                            w3 = *(void*)(x27 + 0x220);
                            if (((w3 >> 0) & 1) == 0) {
                                sub_3132d0(x0, 0x2000000);
                            } else {
                                sub_313250(x0, 0x2000000);
                            }
                            x6 = stack_a8;
                            x7 = 0x10218;
                            x7 = x6 + x7;
                            x8 = stack_88;
                            *(void*)(x7) = x8;
                            x0 = stack_90;
                            x1 = stack_70;
                            x6 = stack_68;
                            x7 = stack_a8;
                            goto label_30c848;
                        }
                    }
                }
            }
            sub_36bea0();
label_30c95c:
            sub_36bea0();
label_30c960:
            sub_365130("ting allArenas/gc/finalizers/executed:finalizers/memory/classes/heap/objects:bytesruntime.SetFinalizer: cannot pass atte...", 0x22);
label_30c970:
            sub_365130("", 0x2c);
label_30c980:
            sub_365130("", 0x19);
label_30c990:
            sub_36bea0(0x400000);
label_30c998:
            sub_365130("", 0x27);
label_30c9a8:
            x7 = *(void*)(x6 + 16);
            *(void*)(x2) = x7;
            x27 = x0 + 0x18000;
            x7 = *(void*)(x27 + 0xec0);
            x27 = x0 + 0x18000;
            x8 = *(void*)(x27 + 0xe90);
            x7 -= x8;
            x27 = x0 + 0x18000;
            *(void*)(x27 + 0xec0) = x7;
            x27 = x0 + 0x18000;
            x7 = *(void*)(x27 + 0xea8);
            *(void*)(x6) = x7;
            x27 = x0 + 0x18000;
            *(void*)(x27 + 0xea8) = x6;
            x4 = x9;
label_30c9e8:
            x6 = *(void*)(x2);
            if (x6 == 0) {
                x2 = x1;
                x1 = xzr;
                x9 = x4;
            } else {
                stack_60 = x6;
                x7 = *(void*)(x6);
                w8 = *(void*)(x6 + 8);
                x9 = x7 - x1;
                __asm("csel x7, x9, x7, ne");
                x8 = x1 + x7;
                if (x7 <= x8 /* unsigned */) {
                    x9 = x8 - 1;
                    __asm("lsr x9, x9, #0x1a");
                    if (x9 < 0x400000 /* unsigned */) {
                        stack_58 = x7;
                        stack_70 = x8;
                        sub_3133d0(x7, x1, "", 16);
                        x1 = stack_40;
                        x2 = stack_b8;
                        x3 = stack_c0;
                        x6 = stack_60;
                        x7 = stack_58;
                        x8 = stack_70;
                        x4 = x0;
                        x0 = stack_a8;
                    } else {
                        x4 = xzr;
                    }
                } else {
                    x4 = xzr;
                }
                x9 = x4;
                if (x4 == x7) {
                    w10 = *(void*)(x6 + 8);
                    __asm("csel x7, x7, x8, ne");
                    *(void*)(x6) = x7;
                    x2 = x1;
                } else {
                    if (x9 != 0) {
                        stack_90 = x9;
                        sub_304180(x9);
                        x0 = stack_a8;
                        x1 = stack_40;
                        x2 = stack_b8;
                        x3 = stack_c0;
                        x6 = stack_60;
                        x9 = stack_90;
                    }
                    goto label_30c9a8;
                }
            }
            if (x1 != 0) {
label_30cb74:
                x6 = x9;
                x7 = x1 + x9;
                if (x9 <= x7 /* unsigned */) {
                    __asm("lsr x8, x9, #0x1a");
                    if (x8 < 0x400000 /* unsigned */) {
                        x7 -= 1;
                        __asm("lsr x7, x7, #0x1a");
                        x7 = 0x20;
                        __asm("csel x7, x7, xzr, hs");
                    } else {
                        x7 = 0x21;
                    }
                } else {
                    x7 = 0x1c;
                }
                if (x7 != 0) {
label_30cbec:
                    sub_365130("an on newly-allocated spanSPMCtried to park scavenger from another goroutinereleased less than one physical page of memo...", 0x2e);
                    goto label_30cc00;
                } else {
                    if ((x9 & 0x3ffffff) != 0) {
                        sub_365130("", 0x21);
                        goto label_30cbec;
                    } else {
                        x0 = x6;
                        goto label_30c774;
                    }
                }
            } else {
                x0 = sub_312dc0(xzr, x2, 0x4000000, "heapnameheadsemalastfdmu", 4);
                if (x0 == 0) {
                    x0 = xzr;
                    x1 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    stack_90 = x0;
                    stack_70 = x1;
                    x1 = stack_a8;
                    x2 = 0x18e90;
                    x0 = x1 + x2;
                    x0 = sub_316400(x0);
                    x1 = stack_90;
                    *(void*)(x0) = x1;
                    x1 = 1;
                    *(void*)(x0 + 8) = w1;
                    x1 = *(uint64_t*)0x6d8fa8;
                    *(uint64_t*)0x6d8fa8 = x0;
                    x0 = sub_316400(stack_80, x1);
                    x9 = stack_90;
                    x1 = x9;
                    x2 = stack_70;
                    x1 = x2 + x1;
                    *(void*)(x0) = x1;
                    x1 = *(uint64_t*)0x6d8fa8;
                    *(void*)(x0 + 16) = x1;
                    *(uint64_t*)0x6d8fa8 = x0;
                    x0 = stack_a8;
                    x3 = stack_c0;
                    x1 = x2;
                    goto label_30cb74;
                }
            }
        } else {
            x1 = stack_40;
            x2 = stack_b8;
            x3 = stack_c0;
            x4 = x0;
            x0 = stack_a8;
            goto label_30c9e8;
        }
    } else {
        x4 = xzr;
        goto label_30c9e8;
    }
}

