// sub_338710 at 0x338710, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_338710()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33878c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(uint64_t*)0x6bd5c8;
    x3 = *(uint64_t*)0x6bd5d8;
    x4 += 0x66c;
    w4 = *(uint64_t*)0x6e566c;
    x3 += x4;
    x4 += 0x620;
    w4 = *(uint64_t*)0x6e5620;
    x3 += x4;
    x2 -= x3;
    x3 = *(uint64_t*)0x6bd5d0;
    if (w3 < w2) {
        sub_365130("", 0x11);
        goto label_33878c;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

