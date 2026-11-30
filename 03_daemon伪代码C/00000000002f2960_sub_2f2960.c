// sub_2f2960 at 0x2f2960, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f2960()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_2f2dd4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_2f2be4:
    x27 += 0x8b0;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    stack_58 = x1;
    x2 = xzr;
    while (true) {
        if (x2 >= x1) {
            break;
        } else {
            x3 = *(void*)(x0)[0]; x4 = *(void*)(x0)[1];
            w5 = *(void*)(x0 + 0x18);
            if (((w5 >> 0) & 1) != 0) {
                x5 = *(void*)(x0 + 16);
                w6 = *(void*)(x0 + 0x19);
                if (((w6 >> 0) & 1) == 0) {
label_2f2c80:
                    *(void*)(x5) = w6;
                } else {
                    w7 = *(void*)(x5);
                    if (((w7 >> 0) & 1) != 0) {
                        goto label_2f2c80;
                    } else {
                        sub_336a30(x0, x1, x2, x3, x4);
                        sub_336fb0("", 0x19);
                        sub_336fb0(stack_90, stack_50);
                        sub_336fb0("", 0x17);
                        sub_336ab0();
                        x0 = stack_88;
                        x1 = stack_58;
                        x2 = stack_48;
                    }
                }
            }
            x0 += 0x20;
            x2 += 1;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = x0;
    while (true) {
label_2f298c:
        if (x1 == 0) {
            break;
        } else {
            x2 = xzr;
            while (true) {
                if (x2 >= x1) {
                    goto label_2f29b8;
                } else {
                    w3 = *(void*)(x0 + x2);
                    if (w3 != 0x2c) {
                        x2 += 1;
                        continue;
                    } else {
                        goto label_2f29b4;
                    }
                    break;
                }
                break;
            }
label_2f29bc:
            if (((x2 >> 63) & 1) == 0) {
                if (x2 > x1 /* unsigned */) {
                    goto label_2f2dcc;
                } else {
                    x3 = x2 + 1;
                    if (x1 < x3 /* unsigned */) {
                        goto label_2f2dc8;
                    } else {
                        x4 = x1 - x2;
                        x4 -= 1;
                        x5 = xzr - x4;
                        x3 &= ((int64_t)x5 >> 63);
                        x3 = x0 + x3;
label_2f29f8:
                        if (x2 < 4) {
label_2f2984:
                            x0 = x3;
                            x1 = x4;
                            continue;
                        } else {
                            w5 = *(void*)(x0);
                            x6 = 0x2e757063;
                            if (w5 != w6) {
                                goto label_2f2984;
                            } else {
                                x1 = xzr;
                                while (true) {
                                    if (x1 >= x2) {
                                        goto label_2f2a3c;
                                    } else {
                                        w5 = *(void*)(x0 + x1);
                                        if (w5 != 0x3d) {
                                            x1 += 1;
                                            continue;
                                        } else {
                                            goto label_2f2a38;
                                        }
                                        break;
                                    }
                                    break;
                                }
label_2f2a40:
                                stack_58 = x4;
                                stack_90 = x3;
                                if (((x1 >> 63) & 1) != 0) {
                                    sub_336a30(x0, x1, x2);
                                    sub_336fb0("", 0x21);
                                    sub_336fb0(stack_70, stack_40);
                                    sub_336fb0("\"\nosLEBE%d-:CpuOffSCXBTFKeyCPUMapErrDirAppSrcFASSDKLenFPSUseIntDepDstVarGIDPidTidUidexttypbtfrawlockeyptrofferrpfdfts_fp...", 2);
                                    sub_336ab0();
                                    x3 = stack_90;
                                    x4 = stack_58;
                                    goto label_2f2984;
                                } else {
                                    if (x1 > x2 /* unsigned */) {
                                        goto label_2f2dc4;
                                    } else {
                                        if (x1 < 4 /* unsigned */) {
                                            goto label_2f2dc0;
                                        } else {
                                            x5 = x1 - 4;
                                            x6 = xzr - x5;
                                            __asm("asr x6, x6, #0x3f");
                                            x6 &= 4;
                                            x7 = x1 + 1;
                                            x8 = x0 + x6;
                                            if (x2 < x7 /* unsigned */) {
                                                goto label_2f2dbc;
                                            } else {
                                                stack_30 = x5;
                                                stack_68 = x8;
                                                x9 = x2 - x1;
                                                x10 = x9 - 1;
                                                stack_28 = x10;
                                                x11 = xzr - x10;
                                                x7 &= ((int64_t)x11 >> 63);
                                                x11 = x0 + x7;
                                                stack_60 = x11;
                                                if (x9 != 3) {
                                                    if (x9 != 4) {
label_2f2b40:
                                                        sub_336a30();
                                                        sub_336fb0("", 16);
                                                        sub_336fb0(stack_60, stack_28);
                                                        sub_336fb0("", 0x20);
                                                        sub_336fb0(stack_68, stack_30);
                                                        sub_336fb0("\"\nosLEBE%d-:CpuOffSCXBTFKeyCPUMapErrDirAppSrcFASSDKLenFPSUseIntDepDstVarGIDPidTidUidexttypbtfrawlockeyptrofferrpfdfts_fp...", 2);
                                                        sub_336ab0();
                                                        x3 = stack_90;
                                                        x4 = stack_58;
                                                        goto label_2f2984;
                                                    } else {
                                                        w7 = *(void*)(x0 + x7);
                                                        x12 = 0x666f;
                                                        if (w7 != w12) {
                                                            goto label_2f2b40;
                                                        } else {
                                                            w7 = *(void*)(x11 + 2);
                                                            if (w7 != 0x66) {
                                                                goto label_2f2b40;
                                                            } else {
label_2f2ae8:
                                                                __asm("cset x7, eq");
                                                                if (x1 != 7) {
label_2f2b20:
                                                                    stack_27 = w7;
                                                                    x27 += 0x8b0;
                                                                    x6 = *(void*)(x27)[0]; x9 = *(void*)(x27)[1];
                                                                    stack_50 = x9;
                                                                    stack_80 = x6;
                                                                    x0 = xzr;
                                                                    while (true) {
                                                                        if (x0 >= x9) {
                                                                            goto label_2f2d28;
                                                                        } else {
                                                                            x10 = x6 + (x0 << 5);
                                                                            x11 = *(void*)(x10)[0]; x2 = *(void*)(x10)[1];
                                                                            if (x2 != x5) {
label_2f2c94:
                                                                                x0 += 1;
                                                                                continue;
                                                                            } else {
                                                                                stack_38 = x0;
                                                                                stack_78 = x10;
                                                                                x0 = sub_2f3790(x11, x8);
                                                                                if (((w0 >> 0) & 1) != 0) {
                                                                                    goto label_2f2cec;
                                                                                } else {
                                                                                    x0 = stack_38;
                                                                                    x3 = stack_90;
                                                                                    x4 = stack_58;
                                                                                    x5 = stack_30;
                                                                                    x6 = stack_80;
                                                                                    w7 = stack_27;
                                                                                    x8 = stack_68;
                                                                                    x9 = stack_50;
                                                                                    goto label_2f2c94;
                                                                                }
                                                                                break;
                                                                            }
                                                                            break;
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    w6 = *(void*)(x0 + x6);
                                                                    x9 = 0x6c61;
                                                                    if (w6 != w9) {
                                                                        goto label_2f2b20;
                                                                    } else {
                                                                        w6 = *(void*)(x8 + 2);
                                                                        if (w6 != 0x6c) {
                                                                            goto label_2f2b20;
                                                                        } else {
                                                                            x5 = *(uint64_t*)0x6b98b8;
                                                                            x0 = xzr;
label_2f2d78:
                                                                            if (x0 >= x5) {
                                                                                goto label_2f2984;
                                                                            } else {
                                                                                x27 += 0x8b0;
                                                                                x6 = *(void*)(x27)[0]; x8 = *(void*)(x27)[1];
                                                                                if (x0 >= x8 /* unsigned */) {
                                                                                    goto label_2f2db8;
                                                                                } else {
                                                                                    x6 += (x0 << 5);
                                                                                    x8 = 1;
                                                                                    *(void*)(x6 + 0x18) = w8;
                                                                                    x27 += 0x8b0;
                                                                                    x6 = *(void*)(x27)[0]; x9 = *(void*)(x27)[1];
                                                                                    if (x0 < x9 /* unsigned */) {
label_2f2d6c:
                                                                                        x6 += (x0 << 5);
                                                                                        *(void*)(x6 + 0x19) = w7;
                                                                                        x0 += 1;
                                                                                        goto label_2f2d78;
                                                                                    } else {
                                                                                        goto label_2f2db4;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    w7 = *(void*)(x0 + x7);
                                                    x12 = 0x6e6f;
                                                    if (w7 != w12) {
                                                        goto label_2f2b40;
                                                    } else {
                                                        goto label_2f2ae8;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                x2 = x1;
                x4 = xzr;
                x3 = xzr;
                goto label_2f29f8;
            }
        }
        break;
    }
    goto label_2f2be4;
label_2f29b4:
    goto label_2f29bc;
label_2f29b8:
    x2 = -1;
    goto label_2f29bc;
label_2f2a38:
    goto label_2f2a40;
label_2f2a3c:
    x1 = -1;
    goto label_2f2a40;
label_2f2cec:
    x3 = 1;
    x4 = stack_78;
    *(void*)(x4 + 0x18) = w3;
    x27 += 0x8b0;
    x4 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
    x6 = stack_38;
    if (x6 >= x5 /* unsigned */) {
        sub_36bea0();
        goto label_2f2d6c;
    } else {
        x5 = x4 + (x6 << 5);
        w6 = stack_27;
        *(void*)(x5 + 0x19) = w6;
        x3 = stack_90;
        x4 = stack_58;
        goto label_2f2984;
    }
    goto label_2f298c;
label_2f2d28:
    sub_336a30();
    sub_336fb0("", 0x1e);
    sub_336fb0(stack_68, stack_30);
    sub_336fb0("\"\nosLEBE%d-:CpuOffSCXBTFKeyCPUMapErrDirAppSrcFASSDKLenFPSUseIntDepDstVarGIDPidTidUidexttypbtfrawlockeyptrofferrpfdfts_fp...", 2);
    sub_336ab0();
    x3 = stack_90;
    x4 = stack_58;
    goto label_2f2984;
label_2f2db4:
    sub_36bea0();
label_2f2db8:
    sub_36bea0();
label_2f2dbc:
    sub_36bea0();
label_2f2dc0:
    sub_36bea0();
label_2f2dc4:
    sub_36bea0();
label_2f2dc8:
    sub_36bea0();
label_2f2dcc:
    sub_36bea0();
    goto label_2f2dd4;
}

