// sub_302dc0 at 0x302dc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_302dc0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    w3 = *(void*)(x0 + 0x128);
    x4 = x3 + 4;
    *(void*)(x0 + 0x128) = w4;
    if (w3 == 12) {
        x3 = *(void*)(x0 + 0xe0);
        *(void*)(x0 + 0x100) = x3;
        x3 = *(void*)(x0 + 0xe8);
        *(void*)(x0 + 0x108) = x3;
        x3 = *(void*)(x0 + 0xf0);
        *(void*)(x0 + 0x110) = x3;
        x3 = *(void*)(x0 + 0xf8);
        *(void*)(x0 + 0x118) = x3;
        *(void*)(x0 + 0x128) = wzr;
    }
    stack_38 = x0;
    x3 = x0 + 0x100;
    sub_302f50(x3, x0, *(void*)(x0 + 0x128));
    x3 = 0x2000000000;
    x4 = stack_38;
    *(void*)(x4 + 0x120) = x3;
    w3 = *(void*)(x4 + 0x128);
    if (w3 == 12) {
        x0 = 0x1c;
        *(void*)(x4 + 0x124) = w0;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

