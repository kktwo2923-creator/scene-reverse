// sub_338b30 at 0x338b30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_338b30()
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
    stack_10 = x30;
    stack_8 = x29;
    *(void*)(x0 + 0x130)[0] = xzr; *(void*)(x0 + 0x130)[1] = xzr;
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        sub_36bbc0(x0, *(void*)(x0 + 0x128));
        *(void*)(x25) = x1;
    }
    *(void*)(x0 + 0x128) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

