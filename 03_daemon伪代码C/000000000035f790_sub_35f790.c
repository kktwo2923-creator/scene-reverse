// sub_35f790 at 0x35f790, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35f790()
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
    stack_80 = x30;
    stack_8 = x29;
    x5 = *(uint64_t*)0x6e58c0;
    if (x5 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = sp + 0x30;
        *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
        *(void*)(x3 + 16)[0] = xzr; *(void*)(x3 + 16)[1] = xzr;
        *(void*)(x3 + 0x20)[0] = xzr; *(void*)(x3 + 0x20)[1] = xzr;
        *(void*)(x3 + 0x30)[0] = xzr; *(void*)(x3 + 0x30)[1] = xzr;
        x0 = sub_36cd80(xzr, xzr, xzr, x3, -1);
        if (x0 == 0) {
            w0 = stack_30;
            *(uint64_t*)0x6ba000 = x0;
            w0 = stack_34;
            *(uint64_t*)0x6ba008 = w0;
            w0 = stack_38;
            *(uint64_t*)0x6ba00c = w0;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

