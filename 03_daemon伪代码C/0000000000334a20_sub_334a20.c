// sub_334a20 at 0x334a20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_334a20()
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
    stack_10 = x28;
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0xf0);
    x2 += 1;
    *(void*)(x1 + 0xf0) = w2;
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    if (((w2 >> 31) & 1) == 0) {
        x2 = 1;
    } else {
        x2 = 1;
        *(void*)(x1 + 0x108) = w2;
    }
    x1 = stack_10;
    x1 = *(void*)(x1 + 0x30);
    x3 = *(void*)(x1 + 0x10c);
    if (w3 != 0) {
        if (w3 == 1) {
            x2 = 2;
            *(void*)(x1 + 0x10c) = w2;
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (w3 == 2) {
                x0 = 3;
                *(void*)(x1 + 0x10c) = w0;
                x0 = 4;
                sub_36c4a0(w0);
            }
            x0 = 5;
            sub_36c4a0(w0);
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        *(void*)(x1 + 0x10c) = w2;
        w1 = *(uint64_t*)0x6e55b0;
        if (((w1 >> 0) & 1) == 0) {
            x1 += 0x61c;
            while (true) {
                __asm("ldaxr w3, [x1]");
                x3 += x2;
                __asm("stlxr w27, w3, [x1]");
                if (x27 == 0) break;
            }
        } else {
            x1 += 0x61c;
            __asm("ldaddal w2, w3, [x1]");
            x3 += x2;
        }
        x0 += 0x7f8;
        sub_30b8d0();
        sub_338d40();
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

