// sub_33a9d0 at 0x33a9d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33a9d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x1 = *(void*)(x28 + 0x30);
    x0 = *(void*)(x1 + 0xd0);
    x27 = *(void*)(x0);
    x1 = 0x3560;
    x1 = x0 + x1;
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = 1;
        while (true) {
            __asm("ldaxr w27, [x1]");
            if (w27 != w2) {
                break;
            } else {
                __asm("stlxr w27, wzr, [x1]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x3, eq");
    } else {
        x2 = 1;
        __asm("sxtw x27, w2");
        __asm("casal w27, wzr, [x1]");
        __asm("cset x3, eq");
    }
    if (((w3 >> 0) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x26 = *(uint64_t*)0x6bd6a8;
        (*x1)(x0, *(void*)(x26));
        x0 += 0x5a0;
        sub_30b8d0();
        x1 = *(uint64_t*)0x6bd6b0;
        x2 = x1 - 1;
        *(uint64_t*)0x6bd6b0 = w2;
        if (w1 == 1) {
            x0 += 0x6b8;
            sub_30b390();
        }
        x0 += 0x5a0;
        sub_30bda0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

