// sub_363130 at 0x363130, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_363130()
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
    x3 = *(void*)(x0);
    sub_362fc0(x3, x0, 1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

