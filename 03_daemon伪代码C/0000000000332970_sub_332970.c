// sub_332970 at 0x332970, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332970()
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
    stack_10 = x30;
    stack_8 = x29;
    x0 = sub_332270();
    x0 = sub_332870(w0);
    sub_35f790(x0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

