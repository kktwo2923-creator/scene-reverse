// sub_318a20 at 0x318a20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_318a20()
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
    sub_318a60(*(void*)(x26 + 8));
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

