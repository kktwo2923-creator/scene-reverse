// sub_3079f0 at 0x3079f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3079f0()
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
    stack_50 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8)[0]; x2 = *(void*)(x26 + 8)[1];
    stack_40 = x1;
    x0 = sub_367bd0(*(void*)(x1), x1, x2);
    if (x0 != 0) {
        stack_30 = x1;
        stack_28 = x0;
        x2 = *(void*)(x0 + 4);
        sub_352000(x1, x2);
        if (x1 > 12) {
            if (x1 != 13) {
                if (x1 != 14) {
label_307d14:
                    if (x1 <= 8) {
label_307d74:
                        x2 = stack_28;
                        w3 = *(void*)(x2);
                        x2 = *(void*)(x2 + 4);
                        x4 = 0x7cd0b7fd;
                        w2 *= w4;
                        x0 = sub_351f50(stack_30, x3 ^ x2);
                        x2 = stack_40;
                        x3 = *(void*)(x2);
                        if (x0 != x3) {
                            x4 = x3 - 1;
                            *(void*)(x2) = x4;
                        }
                        x0 = sub_352a30(stack_28, stack_30, xzr, *(void*)(x2));
                        wzr = w0 + 1;
                        if (wzr != 0) {
                            x0 = 0x16;
                            x1 = stack_38;
                            *(void*)(x1 + 8) = x0;
                            w0 = *(uint64_t*)0x6e5aa0;
                            if (w0 != 0) {
                                x0 = sub_36bbc0(*(void*)(x1));
                                *(void*)(x25) = x0;
                            }
                            x0 = "is not valids.freeindex > s.nelemsbad sweepgen in refillspan has no free spaceruntime: out of memory/gc/scan/globals:byt...";
                            *(void*)(x1) = x0;
                        }
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x2 = *(void*)(x0);
                        x3 = 0x2e656d69746e7572;
                        if (x2 != x3) {
                            goto label_307d74;
                        } else {
                            x0 = 0x1f;
                            x1 = stack_38;
                            *(void*)(x1 + 8) = x0;
                            w0 = *(uint64_t*)0x6e5aa0;
                            if (w0 != 0) {
                                x0 = sub_36bbc0(*(void*)(x1));
                                *(void*)(x25) = x0;
                            }
                            x0 = "";
                            *(void*)(x1) = x0;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    }
                } else {
                    x2 = *(void*)(x0);
                    x3 = 0x6c61436775626564;
                    if (x2 != x3) {
label_307cac:
                        if (/* Ne */ flags) {
label_307ce0:
                            if (/* Ne */ flags) {
                                goto label_307d14;
                            } else {
                                w2 = *(void*)(x0 + 8);
                                x3 = 0x3535366c;
                                if (w2 != w3) {
                                    goto label_307d14;
                                } else {
                                    w2 = *(void*)(x0 + 12);
                                    x3 = 0x3633;
                                    if (w2 != w3) {
                                        goto label_307d14;
                                    } else {
                                        x29 = stack_8;
                                        x30 = stack_0;
                                        return x0;
                                    }
                                }
                            }
                        } else {
                            w4 = *(void*)(x0 + 8);
                            x5 = 0x3732336c;
                            if (w4 != w5) {
                                goto label_307ce0;
                            } else {
                                w4 = *(void*)(x0 + 12);
                                x5 = 0x3836;
                                if (w4 == w5) {
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return x0;
                                } else {
                                    goto label_307ce0;
                                }
                            }
                        }
                    } else {
                        w4 = *(void*)(x0 + 8);
                        x5 = 0x3336316c;
                        if (w4 != w5) {
                            goto label_307cac;
                        } else {
                            w4 = *(void*)(x0 + 12);
                            x5 = 0x3438;
                            if (w4 == w5) {
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                goto label_307cac;
                            }
                        }
                    }
                }
            } else {
                x2 = *(void*)(x0 + 9);
                if (w2 > 0x32) {
                    x2 = *(void*)(x0);
                    x3 = 0x6c61436775626564;
                    if (x2 != x3) {
label_307c30:
                        if (/* Ne */ flags) {
                            goto label_307d14;
                        } else {
                            w2 = *(void*)(x0 + 8);
                            x3 = 0x3931386c;
                            if (w2 != w3) {
                                goto label_307d14;
                            } else {
                                w2 = *(void*)(x0 + 12);
                                if (w2 == 0x32) {
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return x0;
                                } else {
                                    goto label_307d14;
                                }
                            }
                        }
                    } else {
                        w4 = *(void*)(x0 + 8);
                        x5 = 0x3930346c;
                        if (w4 != w5) {
                            goto label_307c30;
                        } else {
                            w4 = *(void*)(x0 + 12);
                            if (w4 == 0x36) {
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                goto label_307c30;
                            }
                        }
                    }
                } else {
                    x2 = *(void*)(x0);
                    x3 = 0x6c61436775626564;
                    if (x2 != x3) {
label_307bc0:
                        if (/* Ne */ flags) {
                            goto label_307d14;
                        } else {
                            w2 = *(void*)(x0 + 8);
                            x3 = 0x3430326c;
                            if (w2 != w3) {
                                goto label_307d14;
                            } else {
                                w2 = *(void*)(x0 + 12);
                                if (w2 == 0x38) {
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return x0;
                                } else {
                                    goto label_307d14;
                                }
                            }
                        }
                    } else {
                        w4 = *(void*)(x0 + 8);
                        x5 = 0x3230316c;
                        if (w4 != w5) {
                            goto label_307bc0;
                        } else {
                            w4 = *(void*)(x0 + 12);
                            if (w4 == 0x34) {
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                goto label_307bc0;
                            }
                        }
                    }
                }
            }
        } else {
            if (x1 != 11) {
                if (x1 != 12) {
                    goto label_307d14;
                } else {
                    x2 = *(void*)(x0);
                    x3 = 0x6c61436775626564;
                    if (x2 != x3) {
label_307b2c:
                        if (/* Ne */ flags) {
label_307b48:
                            if (/* Ne */ flags) {
                                goto label_307d14;
                            } else {
                                w2 = *(void*)(x0 + 8);
                                x3 = 0x3231356c;
                                if (w2 == w3) {
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return x0;
                                } else {
                                    goto label_307d14;
                                }
                            }
                        } else {
                            w4 = *(void*)(x0 + 8);
                            x5 = 0x3635326c;
                            if (w4 == w5) {
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                goto label_307b48;
                            }
                        }
                    } else {
                        w4 = *(void*)(x0 + 8);
                        x5 = 0x3832316c;
                        if (w4 == w5) {
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            goto label_307b2c;
                        }
                    }
                }
            } else {
                x2 = *(void*)(x0);
                x3 = 0x6c61436775626564;
                if (x2 != x3) {
label_307acc:
                    if (/* Ne */ flags) {
                        goto label_307d14;
                    } else {
                        w2 = *(void*)(x0 + 8);
                        x3 = 0x366c;
                        if (w2 != w3) {
                            goto label_307d14;
                        } else {
                            w2 = *(void*)(x0 + 10);
                            if (w2 == 0x34) {
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                goto label_307d14;
                            }
                        }
                    }
                } else {
                    w4 = *(void*)(x0 + 8);
                    x5 = 0x336c;
                    if (w4 != w5) {
                        goto label_307acc;
                    } else {
                        w4 = *(void*)(x0 + 10);
                        if (w4 == 0x32) {
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            goto label_307acc;
                        }
                    }
                }
            }
        }
    } else {
        x0 = 0x1a;
        x1 = stack_38;
        *(void*)(x1 + 8) = x0;
        w0 = *(uint64_t*)0x6e5aa0;
        if (w0 != 0) {
            x0 = sub_36bbc0(*(void*)(x1));
            *(void*)(x25) = x0;
        }
        x0 = "";
        *(void*)(x1) = x0;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

