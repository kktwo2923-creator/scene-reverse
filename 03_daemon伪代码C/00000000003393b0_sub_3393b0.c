// sub_3393b0 at 0x3393b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3393b0()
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
    stack_30 = x30;
    stack_8 = x29;
    w2 = *(void*)(x26 + 16)[0]; w3 = *(void*)(x26 + 16)[1];
    x1 = *(void*)(x26 + 8);
    sub_352e40(*(void*)(x1 + 0x188));
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

