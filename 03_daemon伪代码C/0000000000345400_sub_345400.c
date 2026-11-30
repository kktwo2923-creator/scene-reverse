// sub_345400 at 0x345400, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_345400()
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
    x0 = sub_345240();
    if (x0 == 0) {
        x2 = 1;
        x3 += 0x5f8;
        *(uint64_t*)0x6be5f8 = w2;
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

