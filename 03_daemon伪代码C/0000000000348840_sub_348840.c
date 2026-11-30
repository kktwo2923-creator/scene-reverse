// sub_348840 at 0x348840, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_348840()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x2 += 1;
    *(void*)(x1 + 0x108) = w2;
    x27 = *(void*)(x28);
    x1 = x0 + 0x28;
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = 1;
        while (true) {
            __asm("ldaxr w3, [x1]");
            x3 += x2;
            __asm("stlxr w27, w3, [x1]");
            if (x27 == 0) break;
        }
    } else {
        x2 = 1;
        __asm("ldaddal w2, w3, [x1]");
        x3 += x2;
    }
    if (((w3 >> 31) & 1) != 0) {
        x1 = &sub_3488f0;
        stack_18[0] = x1; stack_18[1] = x0;
        x0 = sp + 0x18;
        sub_3699f0(x0);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

