// sub_355b60 at 0x355b60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355b60()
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
    x0 += 0xbc0;
    sub_30b8d0(x0, x1);
    x1 = stack_10;
    x2 += 0xc08;
    x0 += 0xbc0;
    sub_30bda0(x0, x1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

