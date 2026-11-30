// sub_33ffb0 at 0x33ffb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33ffb0()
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
    x0 = *(void*)(x26 + 8)[0]; x1 = *(void*)(x26 + 8)[1];
    sub_35a6f0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

