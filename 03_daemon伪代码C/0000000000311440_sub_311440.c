// sub_311440 at 0x311440, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_311440()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3115a4:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, w4, x5);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            w4 = stack_28;
            x5 = stack_30;
            continue;
        }
    }
label_3114bc:
    x1 += ((uint64_t)x2 >> 6);
label_3114cc:
    if (x1 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w2 = *(void*)(x1);
        x2 &= x4;
        __asm("ubfx x2, x2, #0x0, #0x8");
        if (w2 != 0) {
            x0 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            w2 = *(uint64_t*)0x6e65b0;
            if (((w2 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxrb w3, [x1]");
                    x2 = x3 | x4;
                    __asm("stlxrb w27, w2, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldsetalb w4, w2, [x1]");
            }
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_50 = x3;
    w3 = *(void*)(x3);
    x3 = x4 & x3;
    __asm("ubfx x3, x3, #0x0, #0x8");
    if (w3 == 0) {
label_311544:
        sub_336a30(x0, x1, x2);
        sub_31d8b0("v' Commonsha256390625headerAnswerLengthsha512 want cmd/gocryptosigned%s: %snil %Tv%d.%d%d-%d\n%w: %wALUOp(AtomicSourceCla...", 4, stack_40, stack_48);
        sub_31d8b0("ad tshangupkillederrno %w: %s\n    \tuint16uint32uint64chan<-<-chan ValuevendorUNSPECVENDORpublicDirect空闲actionfexit+lsm.s...", 3, stack_38, -1);
        x0 = *(void*)(x28 + 0x30);
        x1 = 2;
        *(void*)(x0 + 0x122) = w1;
        sub_365130("", 0x1f);
        goto label_3115a4;
    }
    x1 = *(uint64_t*)0x6d9f78;
    x27 = *(void*)(x1);
    __asm("lsr x2, x0, #0x1a");
    if (x2 >= 0x400000 /* unsigned */) {
label_31153c:
        sub_36bea0(0x400000);
        goto label_311544;
    }
    x1 = *(void*)(x1 + (x2 << 3));
    if (x1 == 0) {
        x1 = xzr;
        x4 = xzr;
    } else {
        x27 = x1 + 0x10000;
        x1 = *(void*)(x27 + 0x1000);
        x27 = *(void*)(x1);
        x2 = x0 & -0x4000000;
        x2 = x0 - x2;
        __asm("lsr x3, x2, #0x6");
        __asm("ubfx x4, x2, #0x3, #0x3");
        x5 = 1;
        __asm("lsl x4, x5, x4");
        if (x3 >= 0x100000 /* unsigned */) {
            sub_36bea0(0x100000);
            goto label_31153c;
        } else {
            goto label_3114bc;
        }
    }
    goto label_3114cc;
}

