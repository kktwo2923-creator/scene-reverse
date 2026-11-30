// sub_3270a0 at 0x3270a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3270a0()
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
    stack_50 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 8)[0]; x1 = *(void*)(x26 + 8)[1];
    x4 = *(void*)(x26 + 0x18);
    stack_40 = x4;
    w3 = *(void*)(x26 + 0x20);
    x5 += 0xbb4;
    w5 = *(uint64_t*)0x6babb4;
    x6 = -0x80000000;
    if (w5 != w6) {
        sub_326890(x0, x1, x2, w3);
        x0 = stack_38;
        x1 = stack_30;
        w3 = stack_2f;
    }
    x0 = sub_327490(x0, x1, xzr);
    x4 = stack_40;
    *(void*)(x4) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

