// sub_33a310 at 0x33a310, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_33a310()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33a608:
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            continue;
        }
    }
label_33a3e8:
    x2 = *(void*)(x0 + 0x160);
    w3 = *(uint64_t*)0x6e6aa0;
    if (w3 != 0) {
        sub_36bbd0(x0, x1, x2, *(void*)(x1));
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x3;
    }
    *(void*)(x1) = x2;
    x1 = x0 + 0x11c;
    stack_30 = x1;
    x2 = 2;
    *(void*)(x1) = w2;
    x2 = *(uint64_t*)0x6be680;
    w3 = *(uint64_t*)0x6e6aa0;
    if (w3 != 0) {
        w0 = sub_36bbf0(x0, x1, x2, *(void*)(x0 + 0x318), *(uint64_t*)0x6be680);
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x3;
        *(void*)(x25 + 16)[0] = x0; *(void*)(x25 + 16)[1] = x4;
    }
    *(uint64_t*)0x6be680 = x0;
    x0 += 0x5a0;
    sub_30bda0(x0, x1, x2);
    x1 = stack_20;
    x2 = *(void*)(x1 + 0x140);
    w3 = *(uint64_t*)0x6e65b0;
    if (((w3 >> 0) & 1) == 0) {
        x0 += 0x730;
        while (true) {
            __asm("ldaxr x3, [x0]");
            x3 += x2;
            __asm("stlxr w27, x3, [x0]");
            if (x27 == 0) break;
        }
    } else {
        x0 += 0x730;
        __asm("ldaddal x2, x3, [x0]");
        x3 += x2;
    }
    x0 = x1 + 0x2a8;
    x0 = *(void*)(x0);
    w2 = *(uint64_t*)0x6e65b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 += 0x48;
        while (true) {
            __asm("ldaxr x3, [x2]");
            x3 += x0;
            __asm("stlxr w27, x3, [x2]");
            if (x27 == 0) break;
        }
    } else {
        x2 += 0x48;
        __asm("ldaddal x0, x3, [x2]");
        x3 += x0;
    }
    sub_3435a0();
    sub_33c0c0();
    x0 += 0x5a0;
    sub_30b8d0();
    x0 = *(uint64_t*)0x6be5d8;
    x0 += 1;
    sub_3437a0(x0);
    x0 += 0x5a0;
    sub_30bda0();
    w0 = stack_48;
    if (((w0 >> 0) & 1) == 0) {
        x0 = stack_20;
        x0 += 0x11c;
        sub_36c4b0(x0);
        x29 = stack_8;
        x30 = stack_0;
        return w0;
    } else {
        x0 = 1;
        x1 = stack_30;
        *(void*)(x1) = w0;
        x29 = stack_8;
        x30 = stack_0;
        return w0;
    }
    stack_40 = x30;
    stack_8 = x29;
    x1 = *(void*)(x28 + 0x30);
    x2 += 0xc60;
    if (x1 == x2) {
label_33a588:
        sub_3435a0();
        sub_33c0c0();
        x0 += 0x5a0;
        sub_30b8d0();
        x0 = *(uint64_t*)0x6be5d8;
        x0 += 1;
        sub_3437a0(x0);
        x0 += 0x5a0;
        sub_30bda0();
        stack_28 = x28;
        x0 = *(void*)(x28 + 0x30);
        x27 = *(void*)(x0);
        x0 += 0x158;
        sub_30b410();
        x0 = stack_28;
        x0 = *(void*)(x0 + 0x30);
        *(void*)(x0 + 0x158) = xzr;
        sub_365130("/thermal/skin-msm", 0x11);
        goto label_33a608;
    }
    stack_48 = w0;
    sub_34cb00(1, x1);
    sub_34ce50();
    x1 = *(void*)(x28 + 0x30);
    *(void*)(x1 + 0x40) = xzr;
    x0 = stack_20;
    x1 = *(void*)(x0 + 0x48);
    if (x1 != 0) {
        x0 = *(void*)(x1)[0]; x1 = *(void*)(x1)[1];
        sub_34e350();
        w2 = *(uint64_t*)0x6e6aa0;
        if (w2 != 0) {
            x0 = stack_20;
            sub_36bbc0(x0, *(void*)(x0 + 0x48));
            *(void*)(x25) = x1;
        } else {
            x0 = stack_20;
        }
        *(void*)(x0 + 0x48) = xzr;
    }
    sub_35fae0();
    x1 = stack_20;
    x0 = *(void*)(x1 + 0x718);
    x27 = *(void*)(x0);
    sub_362510(x0, xzr);
    x0 += 0x5a0;
    sub_30b8d0();
    x0 = stack_20;
    x1 += 0xb78;
    while (true) {
label_33a3d8:
        x2 = *(void*)(x1);
        if (x2 == 0) {
            goto label_33a578;
        }
    }
    goto label_33a3e8;
label_33a3d4:
    x1 = x2 + 0x160;
    goto label_33a3d8;
    if (x2 != x0) {
        goto label_33a3d4;
    }
    goto label_33a3e8;
label_33a578:
    sub_365130(" event close: %wpath cannot be emptyread sample size: %wSHF_OS_NONCONFORMINGinvalid ELF shstrndxinvalid section size3725...", 0x13);
    goto label_33a588;
}

