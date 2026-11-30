// sub_343710 at 0x343710, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_343710()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(w0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = w0;
    x0 += 0x5a0;
    sub_30b8d0();
    x1 = *(uint64_t*)0x6bd5c4;
    x2 = stack_28;
    x1 += x2;
    *(uint64_t*)0x6bd5c4 = w1;
    if (w2 > 0) {
        sub_3437a0();
    }
    x0 += 0x5a0;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

