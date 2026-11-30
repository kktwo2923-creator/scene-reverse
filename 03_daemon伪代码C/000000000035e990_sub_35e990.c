// sub_35e990 at 0x35e990, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35e990()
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
    sub_35e9d0(stack_0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

