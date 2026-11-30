// sub_366af0 at 0x366af0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_366af0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_366dc8:
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            stack_50 = x30;
            stack_8 = x29;
            stack_28 = x28;
            x0 = sub_334d20();
            if (((w0 >> 0) & 1) == 0) {
label_366db4:
                sub_365130("", 0x2a);
                goto label_366dc8;
            } else {
                x2 = stack_28;
                w3 = *(void*)(x2 + 0xe0);
                if (w3 != 7) {
label_366bd4:
                    if (w3 != 8) {
                        if (w3 != 11) {
                            if (w3 < 0x41 /* unsigned */) {
label_366d88:
                                __asm("ubfiz x2, x3, #0x3, #0x20");
                                x2 += (x2 << 1);
                                x3 += 0x4a0;
                                x2 = x3 + x2;
                                x0 = *(void*)(x2 + 8)[0]; x1 = *(void*)(x2 + 8)[1];
                                x0 = sub_362d90();
                                x0 += 0xec0;
                                sub_364d90(x0, x0);
                                goto label_366db4;
                            } else {
                                sub_365130("", 0x17);
                                goto label_366d88;
                            }
                        } else {
                            goto label_366c60;
                        }
                    } else {
                        break;
                    }
                } else {
                    x3 = *(void*)(x2 + 0x100);
                    if (x3 != 2) {
label_366b3c:
                        w3 = *(void*)(x2 + 0xb5);
                        if (((w3 >> 0) & 1) == 0) {
label_366b94:
                            sub_365130("fault[...]float  -%sint16int32int64uint8wlan2table52177AUTH INFO INFO\n.part/dataDONE HASH Share$USERusdt+iter+prog1prog2...", 5);
label_366ba4:
                            sub_333010("", 0x31);
                            x27 += 0x270;
                            x2 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
                            if (x2 == 0) {
label_366bcc:
                                sub_364d90(x2);
                                goto label_366bd4;
                            } else {
                                x2 = *(void*)(x2 + 8);
                                goto label_366bcc;
                            }
                        } else {
                            x2 = *(void*)(x2 + 0x108);
                            sub_333010("", 0x31, x2);
                            x2 = "";
                            stack_30 = x2;
                            x2 = 0x31;
                            x3 = stack_20;
                            stack_38[0] = x2; stack_38[1] = x3;
                            x0 += 0x660;
                            x0 = sub_30a4e0(x0, sp + 0x30);
                            x0 += 0x660;
                            sub_364d90(x0, x0);
                            goto label_366b94;
                        }
                    } else {
                        x3 = *(void*)(x2 + 0x108);
                        if (x3 < 0x1000 /* unsigned */) {
                            goto label_366ba4;
                        } else {
                            goto label_366b3c;
                        }
                    }
                }
            }
        }
    }
    x2 = *(void*)(x2 + 0x100);
    if (x2 == 1) {
label_366c50:
        sub_333200();
label_366bf0:
        sub_333010("rrorGC sweep terminationResetDebugLog (test)chan send (nil chan)flushing proc cachesSIGALRM: alarm clockSIGTERM: termina...", 0x14);
        x27 += 0x260;
        x2 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        if (x2 == 0) {
label_366c18:
            sub_364d90(x2);
label_366c20:
            sub_333010("", 16);
            x27 += 0xe10;
            x2 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
            if (x2 == 0) {
label_366c48:
                sub_364d90(x2);
                goto label_366c50;
            } else {
                x2 = *(void*)(x2 + 8);
                goto label_366c48;
            }
        } else {
            x2 = *(void*)(x2 + 8);
            goto label_366c18;
        }
    } else {
        if (x2 == 2) {
            goto label_366c20;
        } else {
            goto label_366bf0;
        }
    }
label_366c60:
    x3 = *(void*)(x2 + 0x100);
    x4 = x3 | 1;
    if (x4 != 1) {
label_366d64:
        if (x3 == 2) {
label_366c70:
            x3 = *(void*)(x2 + 0x108);
            if (x3 < 0x1000 /* unsigned */) {
label_366d34:
                sub_333010("", 0x31);
                x27 += 0x270;
                x2 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
                if (x2 == 0) {
label_366d5c:
                    sub_364d90(x2);
                    goto label_366d64;
                } else {
                    x2 = *(void*)(x2 + 8);
                    goto label_366d5c;
                }
            } else {
label_366c7c:
                w3 = *(void*)(x2 + 0xb5);
                if (((w3 >> 0) & 1) != 0) {
                    x2 = *(void*)(x2 + 0x108);
                    sub_333010("", 0x31, x2);
                    x2 = "";
                    stack_30 = x2;
                    x2 = 0x31;
                    x3 = stack_18;
                    stack_38[0] = x2; stack_38[1] = x3;
                    x0 += 0x660;
                    x0 = sub_30a4e0(x0, sp + 0x30);
                    x0 += 0x660;
                    sub_364d90(x0, x0);
                    goto label_366d34;
                } else {
                    x2 = *(void*)(x2 + 0x108);
                    __asm("lsr x3, x2, #0x1a");
                    if (x3 < 0x400000 /* unsigned */) {
label_366cb8:
                        x4 = *(uint64_t*)0x6d8f78;
                        x27 = *(void*)(x4);
                        x3 = *(void*)(x4 + (x3 << 3));
                        if (x3 == 0) {
                            x0 = xzr;
label_366c9c:
                            if (x0 == 0) {
label_366ca8:
                                sub_365130("fault[...]float  -%sint16int32int64uint8wlan2table52177AUTH INFO INFO\n.part/dataDONE HASH Share$USERusdt+iter+prog1prog2...", 5);
                                goto label_366cb8;
                            } else {
                                w2 = *(void*)(x0 + 0x65);
                                goto label_366ca8;
                            }
                        } else {
                            __asm("lsr x2, x2, #0xa");
                            x2 &= 0xfff8;
                            x0 = *(void*)(x3 + x2);
                            goto label_366c9c;
                        }
                    } else {
                        x0 = xzr;
                        goto label_366c9c;
                    }
                }
            }
        } else {
            goto label_366c7c;
        }
    } else {
        goto label_366c70;
    }
}

