// sub_3563e0 at 0x3563e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3563e0()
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
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x27 = *(void*)(x0);
    x0 += 8;
    sub_30b8d0(x0);
    x1 = stack_28;
    x0 = *(void*)(x1 + 16);
    w2 = *(uint64_t*)0x6e6aa0;
    if (w2 != 0) {
        sub_36bbc0(x0, x1, *(void*)(x1 + 16));
        *(void*)(x25) = x2;
    }
    *(void*)(x1 + 16) = xzr;
    sub_306360();
    sub_30bda0(stack_10);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

