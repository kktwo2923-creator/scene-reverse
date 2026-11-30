// sub_3684c0 at 0x3684c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3684c0()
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
    stack_30 = x30;
    stack_8 = x29;
    sub_36c6d0();
    x0 = stack_8;
    stack_20 = x0;
    x0 = stack_10;
    sub_36c7b0(w0);
    x2 = stack_8;
    x0 = stack_20;
    x1 = stack_1c;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

