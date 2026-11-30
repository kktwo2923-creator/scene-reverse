// sub_30c430 at 0x30c430, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30c430()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30c6c4:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_30c494:
    if (x2 > 0x400000 /* unsigned */) {
        *(uint64_t*)0x6e6750 = xzr;
    }
    x2 = *(uint64_t*)0x6e6750;
    if (x2 != 0) {
label_30c634:
        x2 = *(uint64_t*)0x6e6758;
        x3 = 1;
        __asm("lsl x4, x3, x2");
        x5 = *(uint64_t*)0x6e6750;
        __asm("csel x4, x4, xzr, lo");
        if (x4 != x5) {
label_30c628:
            x2 += 1;
            *(uint64_t*)0x6e6758 = x2;
            goto label_30c634;
        }
    }
    x0 = xzr;
    x1 = 1;
    while (true) {
label_30c4c0:
        if (x0 >= 0x44) {
            goto label_30c618;
        }
    }
label_30c4f4:
    if (((w1 >> 0) & 1) == 0) {
        sub_365130("", 0x53);
label_30c618:
        sub_365130("", 0x36);
        goto label_30c628;
    }
    x0 += 0xd60;
    sub_3265b0();
    x0 = sub_310300();
    *(uint64_t*)0x6e6820 = x0;
    x0 = xzr;
    while (true) {
        if (x0 < 3) {
            x0 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x0 = sub_347150();
    *(uint64_t*)0x6e6760 = x0;
    x0 = 0x40;
    *(uint64_t*)0x6e6768 = x0;
    x0 = sub_30c370(0x15);
    __asm("lsl x0, x0, #0x1a");
    x1 = 0x3ffffff;
    x0 += x1;
    stack_38 = x0;
    x1 = x0 & -0x4000000;
    stack_20 = x1;
    x2 = 0x7f;
    while (true) {
        if (((x2 >> 63) & 1) != 0) {
            break;
        } else {
            stack_30 = x2;
            x3 = x2 + ((uint64_t)x1 >> 39);
            __asm("ubfx x3, x3, #0x0, #0x8");
            x4 = -0xff0004000000;
            x4 = x0 & x4;
            x3 = x4 | (x3 << 39);
            stack_28 = x3;
            if (x2 <= 0x3f) {
                x4 += 0xfa8;
            } else {
                x4 += 0xc38;
            }
            x0 += 0xbf0;
            x0 = sub_316400(x0, x1, x2, x3, x4);
            x1 = stack_28;
            *(void*)(x0) = x1;
            x1 = stack_40;
            x2 = *(void*)(x1);
            *(void*)(x0 + 16) = x2;
            *(void*)(x1) = x0;
            x1 = stack_30;
            x2 = x1 - 1;
            x0 = stack_38;
            x1 = stack_20;
            continue;
        }
        break;
    }
    x0 = 0x7fffffffffffffff;
    x1 += 0x968;
    *(uint64_t*)0x6e7968 = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x699a04;
    if (w2 != 16) {
label_30c6b0:
        sub_365130("", 0x11);
        goto label_30c6c4;
    }
    x2 = *(uint64_t*)0x6e6748;
    if (x2 == 0) {
label_30c6a0:
        sub_365130("", 0x1e);
        goto label_30c6b0;
    }
    if (x2 > 0x80000 /* unsigned */) {
label_30c690:
        sub_365130("size/gc/scan/stack:bytes/gc/scan/total:bytes/gc/heap/frees:bytes/gc/gomemlimit:bytesp mcache not flushedworkbuf is not e...", 0x14);
        goto label_30c6a0;
    }
    if (x2 < 0x1000 /* unsigned */) {
label_30c680:
        sub_365130("size/gc/scan/stack:bytes/gc/scan/total:bytes/gc/heap/frees:bytes/gc/gomemlimit:bytesp mcache not flushedworkbuf is not e...", 0x14);
        goto label_30c690;
    }
    x3 = x2 - 1;
    if ((x3 & x2) != 0) {
label_30c670:
        sub_365130("ell cmd is nil unsupported scheme: %sBTF types out of rangecreate .rodata map: %wfreeze .rodata map: %wSchedulerImport E...", 0x14);
        goto label_30c680;
    }
    x2 = *(uint64_t*)0x6e6750;
    x3 = x2 - 1;
    if ((x3 & x2) != 0) {
        sub_365130("", 0x19);
        goto label_30c670;
    }
    goto label_30c494;
label_30c4bc:
    x0 += 1;
    goto label_30c4c0;
    x2 += 0x120;
    w3 = *(void*)(x2 + x0);
    if (w3 > 1 /* unsigned */) {
        x1 = xzr;
    }
    x3 += 0xa00;
    w4 = *(void*)(x3 + (x0 << 1));
    if (x4 != 0x200) {
        goto label_30c4bc;
    }
    goto label_30c4f4;
}

