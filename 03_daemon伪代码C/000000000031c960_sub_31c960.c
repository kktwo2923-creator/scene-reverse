// sub_31c960 at 0x31c960, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31c960()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31cec8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_31c984:
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2 + 0xb8);
    x3 = *(void*)(x2 + 0x30);
    x27 = *(void*)(x3);
    x4 = *(void*)(x0 + 0x848);
    if ((x1 & 12) == 0) {
        x6 = xzr;
        x5 = 0x7fffffffffffffff;
    } else {
        x5 = 0x186a0;
        x5 += x4;
        if (((w1 >> 2) & 1) == 0) {
            x6 = x1 & 8;
            x6 += 0x358;
            __asm("csel x6, x6, xzr, ne");
        } else {
            x6 += 0x360;
        }
    }
    stack_78 = x0;
    stack_80 = x1;
    stack_50 = x2;
    stack_58 = x6;
    x3 = *(void*)(x3 + 0xd0);
    stack_60 = x3;
    x7 += 0xa98;
    w7 = *(uint64_t*)0x6bba98;
    x8 += 0xa9c;
    w8 = *(uint64_t*)0x6bba9c;
    if (w8 <= w7 /* unsigned */) {
        while (true) {
label_31ca4c:
            w7 = *(void*)(x2 + 0xb1);
            if (((w7 >> 0) & 1) == 0) {
                x7 = xzr;
            } else {
                if (((w1 >> 0) & 1) == 0) {
                    x7 += 0x688;
                    w7 = *(uint64_t*)0x6bd688;
                    __asm("ubfx x7, x7, #0x0, #0x8");
                    if (w7 == 0) {
                        x27 = *(void*)(x3);
                        w7 = *(void*)(x3 + 0x3560);
                        __asm("cset x7, ne");
                    } else {
                        x7 = 1;
                    }
                } else {
                    x7 = 1;
                }
            }
        }
        x1 = x0;
        x4 = x2;
        x0 = stack_78;
    } else {
        stack_20 = x4;
        stack_28 = x5;
        __asm("cset x7, ne");
        stack_1f = w7;
label_31cdc0:
        w8 = *(void*)(x2 + 0xb1);
        if (((w8 >> 0) & 1) == 0) {
            x8 = xzr;
        } else {
            if (((w1 >> 0) & 1) == 0) {
                x8 += 0x688;
                w8 = *(uint64_t*)0x6bd688;
                __asm("ubfx x8, x8, #0x0, #0x8");
                if (w8 == 0) {
                    x27 = *(void*)(x3);
                    w8 = *(void*)(x3 + 0x3560);
                    __asm("cset x8, ne");
                } else {
                    x8 = 1;
                }
            } else {
                x8 = 1;
            }
        }
        if (((w8 >> 0) & 1) != 0) {
            goto label_31ca4c;
        } else {
            sub_31c870();
            if (((w1 >> 0) & 1) == 0) {
                x0 = stack_78;
                x1 = stack_80;
                x2 = stack_50;
                x3 = stack_60;
                x4 = stack_20;
                x5 = stack_28;
                x6 = stack_58;
                goto label_31ca4c;
            } else {
                sub_31aa70(stack_78, x0, stack_1f);
                x0 = stack_58;
                if (x0 != 0) {
                    x26 = x0;
                    x0 = (*x1)(x0, *(void*)(x0));
                    x1 = x0;
                    x0 = stack_58;
                } else {
                    x1 = xzr;
                }
                if (((w1 >> 0) & 1) != 0) {
                    x0 = stack_78;
                    x1 = stack_80;
                    x4 = stack_20;
                } else {
                    x1 = stack_78;
                    w2 = *(void*)(x1 + 0x851);
                    if (((w2 >> 0) & 1) != 0) {
                        *(void*)(x1 + 0x851) = wzr;
                        w2 = *(uint64_t*)0x6e5600;
                        if (w2 == 1) {
                            x0 += 0x960;
                            sub_320340();
                            x0 = stack_58;
                            x1 = stack_78;
                        }
                    }
label_31cda0:
                    x0 = x1;
                    x1 = stack_80;
                    x2 = stack_50;
                    x3 = stack_60;
                    x4 = stack_20;
                    x5 = stack_28;
                    x6 = stack_58;
                    w7 = stack_1f;
                    goto label_31cdc0;
                }
            }
        }
    }
label_31cd2c:
    x2 = *(void*)(x0 + 0x848);
    if (x2 > 0) {
        w3 = *(uint64_t*)0x6e55b0;
        if (((w3 >> 0) & 1) == 0) {
            x3 += 0xa00;
            while (true) {
                __asm("ldaxr x5, [x3]");
                x5 += x2;
                __asm("stlxr w27, x5, [x3]");
                if (x27 == 0) break;
            }
        } else {
            x3 += 0xa00;
            __asm("ldaddal x2, x5, [x3]");
            x5 += x2;
        }
        if (((w1 >> 1) & 1) != 0) {
            x1 = *(void*)(x0 + 0x848);
            sub_31bf40(x1 - x4);
            x0 = stack_78;
        }
        *(void*)(x0 + 0x848) = xzr;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e5aa0;
    if (((w2 >> 0) & 1) == 0) {
        sub_365130("", 0x17);
        goto label_31cec8;
    }
    goto label_31c984;
label_31ca30:
    x0 = x1;
    x1 = stack_80;
    x6 = x4;
    x4 = x2;
    x5 = x3;
    x2 = stack_50;
    x3 = stack_60;
    goto label_31ca4c;
    if (((w7 >> 0) & 1) == 0) {
        stack_48 = x4;
        stack_28 = x5;
        x7 = *(uint64_t*)0x6bb820;
        if (x7 == 0) {
            sub_325ad0();
            x0 = stack_78;
            x1 = stack_80;
            x2 = stack_50;
            x3 = stack_60;
            x4 = stack_48;
            x5 = stack_28;
            x6 = stack_58;
        }
        x7 = *(void*)(x0 + 8);
        if (x7 == 0) {
label_31caf8:
            x7 = xzr;
label_31cafc:
            if (x7 != 0) {
                x8 = xzr;
            } else {
                w7 = *(void*)(x0 + 0x18)[0]; w8 = *(void*)(x0 + 0x18)[1];
                if (w7 != w8) {
                    x8 = x0 + 0x20;
                    x9 = x7 & 0xff;
                    x7 += 1;
                    x8 = *(void*)(x8 + (x9 << 3));
                    *(void*)(x0 + 0x18) = w7;
                } else {
                    x8 = xzr;
                }
                if (x8 == 0) {
                    x0 = sub_3257c0();
                    if (x0 == 0) {
                        x0 = sub_31e1c0(stack_78);
                        if (x0 == 0) {
                            sub_330a60();
                            x0 = sub_3257c0(stack_78);
                            if (x0 == 0) {
                                stack_30 = x0;
                                x0 = sub_31e1c0(stack_78);
                                if (x0 == 0) {
                                    sub_31ed20(stack_78);
                                }
                                x1 = x0;
                                x0 = stack_30;
                            } else {
                                x1 = xzr;
                            }
                            x2 = x0;
                            x0 = x1;
                            x1 = x2;
                        } else {
                            x1 = xzr;
                        }
                        x2 = x1;
                        x1 = x0;
                        x0 = x2;
                    } else {
                        x1 = xzr;
                    }
                    x2 = stack_50;
                    x3 = stack_60;
                    x4 = stack_48;
                    x5 = stack_28;
                    x6 = stack_58;
                    x8 = x1;
                    x7 = x0;
                    x0 = stack_78;
                    x1 = stack_80;
                } else {
                    x7 = xzr;
                }
            }
            if (x7 != 0) {
                sub_31f930(x7, x0);
label_31cbf8:
                x1 = stack_78;
                w2 = *(void*)(x1 + 0x851);
                if (((w2 >> 0) & 1) != 0) {
                    *(void*)(x1 + 0x851) = wzr;
                    w2 = *(uint64_t*)0x6e5600;
                    if (w2 == 1) {
                        x0 += 0x960;
                        sub_320340();
                        x1 = stack_78;
                    }
                }
                x2 = *(void*)(x1 + 0x848);
                if (x2 < 0x7d0) {
                    x0 = stack_80;
                    x4 = stack_58;
                    x2 = stack_48;
                    x3 = stack_28;
                    goto label_31ca30;
                } else {
                    w3 = *(uint64_t*)0x6e55b0;
                    if (((w3 >> 0) & 1) == 0) {
                        x3 += 0xa00;
                        while (true) {
                            __asm("ldaxr x4, [x3]");
                            x4 += x2;
                            __asm("stlxr w27, x4, [x3]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x3 += 0xa00;
                        __asm("ldaddal x2, x4, [x3]");
                        x4 += x2;
                    }
                    x0 = stack_80;
                    if (((w0 >> 1) & 1) != 0) {
                        x1 = *(void*)(x1 + 0x848);
                        x2 = stack_48;
                        sub_31bf40(x1 - x2);
                        x0 = stack_80;
                        x1 = stack_78;
                        x2 = xzr;
                    } else {
                        x2 = stack_48;
                    }
                    x3 = *(void*)(x1 + 0x848);
                    *(void*)(x1 + 0x848) = xzr;
                    x4 = stack_28;
                    x3 = x4 - x3;
                    if (x3 > 0) {
                        x4 = stack_58;
                        goto label_31ca30;
                    } else {
                        x4 = 0x186a0;
                        x3 += x4;
                        x4 = stack_58;
                        if (x4 != 0) {
                            x26 = x4;
                            x0 = (*x0)(*(void*)(x4), x1, x2, x3);
                            x1 = stack_78;
                            x2 = stack_38;
                            x3 = stack_40;
                            x4 = stack_58;
                            x5 = x0;
                            x0 = stack_80;
                        } else {
                            x5 = xzr;
                        }
                        if (((w5 >> 0) & 1) == 0) {
                            goto label_31ca30;
                        } else {
                            goto label_31cd00;
                        }
                    }
                }
            } else {
                if (x8 != 0) {
                    sub_31ef60(x8, x0);
                    goto label_31cbf8;
                }
            }
        } else {
            x8 = *(void*)(x7 + 16);
            if (x8 == 0) {
                goto label_31caf8;
            } else {
                x8 -= 1;
                *(void*)(x7 + 16) = x8;
                if (x8 >= 0xfd /* unsigned */) {
                    sub_36bea0(0xfd);
                    goto label_31cda0;
                } else {
                    x7 += 0x18;
                    x7 = *(void*)(x7 + (x8 << 3));
                    goto label_31cafc;
                }
            }
        }
    }
    goto label_31cd2c;
}

