// sub_347c60 at 0x347c60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347c60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_348014:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    __asm("fmov s0, wzr");
    stack_2c = 0;
    __asm("fmov d0, xzr");
    stack_30 = 0;
    stack_24 = wzr;
    x2 = 1;
    stack_28 = w2;
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = 2;
        x4 = sp + 0x28;
        while (true) {
            __asm("ldaxr w27, [x4]");
            if (w27 != w2) {
                break;
            } else {
                __asm("stlxr w27, w3, [x4]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x5, eq");
    } else {
        x3 = 2;
        x4 = sp + 0x28;
        __asm("sxtw x27, w2");
        __asm("casal w27, w3, [x4]");
        __asm("cset x5, eq");
    }
    if (((w5 >> 0) & 1) == 0) {
label_348000:
        sub_365130("tGv7VmpHPinPathHI9WPyCHJ7EIErSysFileEntsizeI9fkIJxL3BoostIk3micGIndJeU3Isc1nfBJIHtV4JJNcAn2hJPgDb38Jg2yn4gKDLHyATMapSpec...", 4);
        goto label_348014;
    }
    w2 = stack_28;
    if (w2 != 2) {
label_347ff0:
        sub_365130("cas2", 4);
        goto label_348000;
    }
    x2 = 4;
    stack_28 = w2;
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = 5;
        x3 = 6;
        while (true) {
            __asm("ldaxr w27, [x4]");
            if (w27 != w2) {
                break;
            } else {
                __asm("stlxr w27, w3, [x4]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x5, eq");
    } else {
        x2 = 5;
        x3 = 6;
        __asm("sxtw x27, w2");
        __asm("casal w27, w3, [x4]");
        __asm("cset x5, eq");
    }
    if (((w5 >> 0) & 1) != 0) {
label_347fe0:
        sub_365130("cas3", 4);
        goto label_347ff0;
    }
    w2 = stack_28;
    if (w2 != 4) {
label_347fd0:
        sub_365130("cas4", 4);
        goto label_347fe0;
    }
    x2 = -1;
    stack_28 = w2;
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = -2;
        while (true) {
            __asm("ldaxr w27, [x4]");
            if (w27 != w2) {
                break;
            } else {
                __asm("stlxr w27, w3, [x4]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x5, eq");
    } else {
        x3 = -2;
        __asm("sxtw x27, w2");
        __asm("casal w27, w3, [x4]");
        __asm("cset x5, eq");
    }
    if (((w5 >> 0) & 1) == 0) {
label_347fc0:
        sub_365130("cas5", 4);
        goto label_347fd0;
    }
    w4 = stack_28;
    wzr = w4 + 2;
    if (wzr != 0) {
label_347fb0:
        sub_365130("cas6quituintint8chanfunccall*?[\\mlmephy1phy0type__apwifidownprefaddrudp4wpa2wpa3showlistuid:###\npkg dir %%%\nKMGTapk/GET ...", 4);
        goto label_347fc0;
    }
    x4 = 0x1010101;
    stack_24 = w4;
    w4 = *(uint64_t*)0x6e55b0;
    if (((w4 >> 0) & 1) == 0) {
        x4 = -16;
        x5 = sp + 0x25;
        while (true) {
            __asm("ldaxrb w7, [x5]");
            x6 = x7 | x4;
            __asm("stlxrb w27, w6, [x5]");
            if (x27 == 0) break;
        }
    } else {
        x4 = -16;
        x5 = sp + 0x25;
        __asm("ldsetalb w4, w6, [x5]");
    }
    w4 = stack_24;
    if (w4 != 1) {
label_347fa0:
        sub_365130("", 9);
        goto label_347fb0;
    }
    w4 = stack_25;
    if (w4 != 0xf1) {
        goto label_347fa0;
    }
    w4 = stack_26;
    if (w4 != 1) {
        goto label_347fa0;
    }
    w4 = stack_27;
    if (w4 != 1) {
        goto label_347fa0;
    }
    x4 = 0xffffffff;
    stack_24 = w4;
    w4 = *(uint64_t*)0x6e55b0;
    if (((w4 >> 0) & 1) == 0) {
        x4 = 1;
        while (true) {
            __asm("ldaxrb w7, [x5]");
            x6 = x7 & x4;
            __asm("stlxrb w27, w6, [x5]");
            if (x27 == 0) break;
        }
    } else {
        x4 = 1;
        __asm("mvn x27, x4");
        __asm("ldclralb w27, w6, [x5]");
    }
    w4 = stack_24;
    if (w4 != 0xff) {
label_347f90:
        sub_365130("d8float64nanfloat32nanactive < 0unknown pcowner diedterminated/setgroupscomplex128t.Kind == start-scan%s (%d/%d)kretprob...", 10);
        goto label_347fa0;
    }
    w4 = stack_25;
    if (w4 != 1) {
        goto label_347f90;
    }
    w4 = stack_26;
    if (w4 != 0xff) {
        goto label_347f90;
    }
    w4 = stack_27;
    if (w4 != 0xff) {
        goto label_347f90;
    }
    x4 = -1;
    stack_30 = x4;
    __asm("fmov d0, x4");
    __asm("fcmp d0, d0");
    if (0 == 0) {
label_347f80:
        sub_365130("anfloat32nanactive < 0unknown pcowner diedterminated/setgroupscomplex128t.Kind == start-scan%s (%d/%d)kretprobe+uretprob...", 10);
        goto label_347f90;
    }
    if (/* Eq */ flags) {
label_347f70:
        sub_365130("", 11);
        goto label_347f80;
    }
    x4 = -2;
    __asm("fmov d0, x4");
    0 = stack_30;
    __asm("fcmp d1, d0");
    if (0 == 0) {
label_347f60:
        sub_365130("", 11);
        goto label_347f70;
    }
    if (/* Eq */ flags) {
label_347f50:
        sub_365130("", 11);
        goto label_347f60;
    }
    stack_2c = w2;
    __asm("fmov s0, w2");
    __asm("fcmp s0, s0");
    if (0 == 0) {
label_347f40:
        sub_365130("anactive < 0unknown pcowner diedterminated/setgroupscomplex128t.Kind == start-scan%s (%d/%d)kretprobe+uretprobe+tc/ingre...", 10);
        goto label_347f50;
    }
    __asm("fmov s0, w3");
    0 = stack_2c;
    __asm("fcmp s1, s0");
    if (0 == 0) {
label_347f30:
        sub_365130("", 11);
        goto label_347f40;
    }
    sub_3479f0();
    x0 = xzr;
    while (true) {
        x2 = 1;
        __asm("lsl x3, x2, x0");
        __asm("csel x3, x3, xzr, lo");
        if (w3 < 0x800) {
            x0 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    if (/* Ne */ flags) {
label_347f20:
        sub_365130("", 0x1c);
        goto label_347f30;
    }
    sub_36bbb0();
    w0 = stack_8;
    if (((w0 >> 0) & 1) == 0) {
        sub_365130("ist too longcannot allocate memoryremote address changedprotocol not availableprotocol not supportedaddress already in u...", 0x16);
        goto label_347f20;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

