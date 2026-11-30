// sub_305f70 at 0x305f70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_305f70()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8);
    x27 = *(void*)(x1);
    sub_30bda0(x1 + 0x68);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

