// sub_340c20 at 0x340c20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_340c20()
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
    x0 = *(void*)(x26 + 8)[0]; x1 = *(void*)(x26 + 8)[1];
    x0 = sub_340c90(x0, x1, *(void*)(x26 + 0x18), xzr, xzr);
    x5 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x5 + 0xd0);
    sub_345470(x5, x0, 1);
    w5 = *(uint64_t*)0x6e55b8;
    if (((w5 >> 0) & 1) != 0) {
        sub_3652d0();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

