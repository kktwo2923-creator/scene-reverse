// sub_319370 at 0x319370, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_319370()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_31961c:
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_319394:
    stack_48 = x0;
    x0 += 0xd60;
    sub_30b8d0();
    w1 = *(uint64_t*)0x6d9ea0;
    x1 += 2;
    *(uint64_t*)0x6d9ea0 = w1;
    x1 += 0xbb4;
    *(uint64_t*)0x6babb4 = wzr;
    x1 += 0xec8;
    *(uint64_t*)0x6d9ec8 = xzr;
    x27 += 0xfd0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x3 = *(uint64_t*)0x6d9fe0;
    x27 += 8;
    *(void*)(x27)[0] = x2; *(void*)(x27)[1] = x3;
    w2 = *(uint64_t*)0x6e6aa0;
    if (w2 != 0) {
        sub_36bbd0(x0, x1, *(uint64_t*)0x6da000);
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x2;
    }
    *(uint64_t*)0x6da000 = x1;
    x1 += 0xee8;
    *(uint64_t*)0x6d9ee8 = xzr;
    x1 += 0xef0;
    *(uint64_t*)0x6d9ef0 = xzr;
    x0 += 0xd60;
    sub_30bda0();
    x1 += 0xbb8;
    *(uint64_t*)0x6babb8 = wzr;
    x1 = stack_48;
    if (x1 != 2) {
        x0 += 0xba0;
        sub_30b8d0();
        w1 = *(uint64_t*)0x6babb0;
        if (((w1 >> 0) & 1) != 0) {
            *(uint64_t*)0x6babb0 = wzr;
            sub_338b90(*(uint64_t*)0x6baba8, xzr, 1);
        }
        x0 += 0xba0;
        sub_30bda0();
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 += 0xd60;
        sub_30b8d0();
        __asm("fmov d0, xzr");
        *(uint64_t*)0x6d9ee0 = 0;
        x0 += 0xd60;
        sub_30bda0();
        x27 += 0x6d0;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        stack_28 = x2;
        stack_30 = x1;
        x0 = xzr;
        while (true) {
            if (x0 < x2) {
                stack_20 = x0;
                x1 = *(void*)(x1 + (x0 << 3));
                sub_310b90(*(void*)(x1 + 0x38));
                x1 = stack_20;
                x0 = x1 + 1;
                x1 = stack_30;
                x2 = stack_28;
                continue;
            } else {
                break;
            }
            break;
        }
        while (true) {
            x0 = sub_323c20();
            xzr = x0 + 1;
            if (xzr == 0) break;
        }
        sub_326050();
        while (true) {
            x0 = sub_326160(xzr);
            if (((w0 >> 0) & 1) == 0) break;
        }
        sub_31ec10();
        while (true) {
label_319578:
            x0 += 0x60c;
            w1 = *(uint64_t*)0x6e660c;
            __asm("ubfx x2, x1, #0x1, #0x1f");
            x3 = x2 + 1;
            x4 = 0xaaaaaaab;
            x3 *= x4;
            __asm("lsr x3, x3, #0x3a");
            __asm("lsl x3, x3, #0x19");
            x3 += (x3 << 1);
            x2 -= x3;
            x2 += 1;
            x2 += x2;
            w3 = *(uint64_t*)0x6e65b0;
            if (((w3 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w27, [x0]");
                    if (w27 != w1) {
                        break;
                    } else {
                        __asm("stlxr w27, w2, [x0]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x3, eq");
            } else {
                __asm("sxtw x27, w1");
                __asm("casal w27, w2, [x0]");
                __asm("cset x3, eq");
            }
        }
label_3195f4:
        sub_32e140();
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_40 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e6600;
    if (w2 != 0) {
        sub_365130("", 0x29);
        goto label_31961c;
    }
    goto label_319394;
    if (((w3 >> 0) & 1) == 0) {
        goto label_319578;
    }
    goto label_3195f4;
}

