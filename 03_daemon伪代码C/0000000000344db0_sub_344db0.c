// sub_344db0 at 0x344db0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_344db0()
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
    x0 += 0x5a8;
    sub_30b130(x0, x0);
    x2 = *(uint64_t*)0x6bd5c0;
    x2 += 1;
    sub_3437a0(x0, x1, w2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

