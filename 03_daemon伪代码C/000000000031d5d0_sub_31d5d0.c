// sub_31d5d0 at 0x31d5d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31d5d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31d888:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    if ((x0 & 7) != 0) {
label_31d874:
        sub_365130("activeSweepmheap.freeSpanLocked - invalid freefailed to get or create weak handleattempt to clear non-empty span setrunt...", 0x23);
        goto label_31d888;
    }
    x6 = *(void*)(x3 + 0x68);
    x6 -= 16;
    if (x6 > 0x1f0 /* unsigned */) {
        x7 = *(void*)(x3 + 0x48);
        x27 = *(void*)(x7);
        x6 = x7 + ((uint64_t)x5 >> 3);
    } else {
        __asm("lsr x6, x5, #0x3");
        x7 = *(void*)(x3 + 0x18);
        x8 = 0x1f80;
        x7 += x8;
        x27 = *(void*)(x7);
        if (x6 >= 0x3f /* unsigned */) {
label_31d86c:
            sub_36bea0(0x3f);
            goto label_31d874;
        } else {
            x6 = x7 + 0x40;
            x6 += ((uint64_t)x5 >> 3);
        }
    }
    stack_48 = x0;
    x7 = x5 & 7;
    x8 = 1;
    __asm("lsl x7, x8, x7");
    w9 = *(uint64_t*)0x6e65b3;
    if (((w9 >> 0) & 1) != 0) {
        stack_60 = x3;
        stack_68 = x4;
        x0 = sub_311440(x0, x1, x2, x6, x7);
        if (((w0 >> 0) & 1) != 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x2 = *(uint64_t*)0x6e6118;
            x0 = stack_48;
            x3 = stack_60;
            x4 = stack_68;
label_31d794:
            w2 = *(void*)(x3 + 0x62);
            if (((w2 >> 0) & 1) != 0) {
                x0 = *(void*)(x4 + 0x840);
                x1 = *(void*)(x3 + 0x68);
                x0 += x1;
                *(void*)(x4 + 0x840) = x0;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                __asm("prfm pldl1keep, [x0]");
                x2 = *(void*)(x4 + 8);
                if (x2 == 0) {
label_31d7d0:
                    sub_325500(x4, x0);
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x3 = *(void*)(x2 + 16);
                    if (x3 == 0xfd) {
                        goto label_31d7d0;
                    } else {
                        if (/* AboveEq */ flags) {
                            sub_36bea0(0xfd);
label_31d818:
                            sub_36bea0(0x400000);
label_31d820:
                            sub_31d8b0("basesizezonedonewallwhennextmapsukeecapetuna_penpingexitmovecopytruekonaalorgamezuma\n#F[port/exepid_POSTunix%.2f4.19path...", 4, x1, x2);
                            sub_31d8b0("obj...intdevphyadddel-A cmdgetapk%%%%dBLANtp+xdp5.25.54.65.65.0MIT???5.7tcx6.66.7%d\n///%25+0x125625nanNaN): TTLaes", 3, stack_48, -1);
                            x4 = *(void*)(x28 + 0x30);
                            x5 = 2;
                            sub_365130("marking free object", 0x13, x2, x3, x4, w5);
                            goto label_31d86c;
                        } else {
                            x1 = x2 + 0x18;
                            *(void*)(x1 + (x3 << 3)) = x0;
                            x0 = *(void*)(x2 + 16);
                            x0 += 1;
                            *(void*)(x2 + 16) = x0;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    }
                }
            }
        }
    } else {
        x9 = *(uint64_t*)0x6e70bc;
        if (w9 <= 0) {
label_31d698:
            w2 = *(void*)(x6);
            x2 &= x7;
            __asm("ubfx x2, x2, #0x0, #0x8");
            if (w2 != 0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                w2 = *(uint64_t*)0x6e55b0;
                if (((w2 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxrb w5, [x6]");
                        x2 = x5 | x7;
                        __asm("stlxrb w27, w2, [x6]");
                        if (x27 == 0) break;
                    }
                } else {
                    __asm("ldsetalb w7, w2, [x6]");
                }
                x2 = *(void*)(x3 + 0x18);
                x5 = *(uint64_t*)0x6d8f78;
                x27 = *(void*)(x5);
                __asm("lsr x6, x2, #0x1a");
                if (x6 >= 0x400000 /* unsigned */) {
                    goto label_31d818;
                } else {
                    x5 = *(void*)(x5 + (x6 << 3));
                    x27 = *(void*)(x5);
                    x6 = 0x10400;
                    x5 += x6;
                    __asm("ubfx x6, x2, #0x10, #0xa");
                    w7 = *(void*)(x5 + x6);
                    __asm("ubfx x2, x2, #0xd, #0x3");
                    __asm("lsl x2, x8, x2");
                    x7 &= x2;
                    x5 += x6;
                    __asm("ubfx x6, x7, #0x0, #0x8");
                    if (w6 == 0) {
                        w6 = *(uint64_t*)0x6e55b0;
                        if (((w6 >> 0) & 1) == 0) {
                            while (true) {
                                __asm("ldaxrb w7, [x5]");
                                x6 = x7 | x2;
                                __asm("stlxrb w27, w6, [x5]");
                                if (x27 == 0) break;
                            }
                        } else {
                            __asm("ldsetalb w2, w6, [x5]");
                        }
                    }
                    goto label_31d794;
                }
            }
        } else {
            w9 = *(void*)(x3 + 0x30);
            if (x5 < x9 /* unsigned */) {
                goto label_31d698;
            } else {
                x9 = *(void*)(x3 + 0x40);
                x27 = *(void*)(x9);
                x5 = x9 + ((uint64_t)x5 >> 3);
                w5 = *(void*)(x5);
                x5 &= x7;
                __asm("ubfx x5, x5, #0x0, #0x8");
                if (w5 == 0) {
                    goto label_31d820;
                } else {
                    goto label_31d698;
                }
            }
        }
    }
}

