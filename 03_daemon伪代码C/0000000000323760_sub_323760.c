// sub_323760 at 0x323760, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_323760()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_323868:
            sub_369b70(x0, w1, w2, x30);
            x0 = stack_8;
            w1 = stack_10;
            w2 = stack_14;
            continue;
        }
    }
label_3237e4:
    x1 = 0x7fffffff;
    wzr = w2 + w1;
    if (wzr != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = *(uint64_t*)0x6e60c0;
        if (w1 > 0) {
            x1 += 0x9c8;
            x1 = *(uint64_t*)0x6e69c8;
            x1 += 0xec8;
            x1 = *(uint64_t*)0x6d8ec8;
        }
        x0 += 0x2a0;
        sub_312360();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6d8ea0;
    if (w1 != w2) {
label_323854:
        sub_365130("", 0x31);
        goto label_323868;
    }
    while (true) {
label_323788:
        w2 = *(void*)(x0);
        x3 = x2 & 0x7fffffff;
        x3 -= 1;
        x4 = -0x80000000;
        if (w3 >= w4 /* unsigned */) {
            goto label_323844;
        }
    }
    goto label_3237e4;
    x3 = x2 - 1;
    w4 = *(uint64_t*)0x6e55b0;
    if (((w4 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr w27, [x0]");
            if (w27 != w2) {
                break;
            } else {
                __asm("stlxr w27, w3, [x0]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x4, eq");
    } else {
        __asm("sxtw x27, w2");
        __asm("casal w27, w3, [x0]");
        __asm("cset x4, eq");
    }
    if (((w4 >> 0) & 1) == 0) {
        goto label_323788;
    }
    goto label_3237e4;
label_323844:
    sub_365130("weak handleattempt to clear non-empty span setruntime: close polldesc w/o unblockruntime: inconsistent read deadlinefind...", 0x23);
    goto label_323854;
}

