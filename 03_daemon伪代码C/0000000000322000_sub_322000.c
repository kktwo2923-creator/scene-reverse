// sub_322000 at 0x322000, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_322000()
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
    stack_40 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 0x18)[0]; x2 = *(void*)(x26 + 0x18)[1];
    x4 = *(void*)(x26 + 0x28);
    x5 = *(void*)(x26 + 8)[0]; x0 = *(void*)(x26 + 8)[1];
    stack_30 = x5;
    x5 = *(void*)(x5);
    x0 = sub_322060(x0, x1, x2, x4 - x5);
    x4 = stack_30;
    x5 = *(void*)(x4);
    x5 += x0;
    *(void*)(x4) = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

