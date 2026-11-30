// sub_32fa00 at 0x32fa00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32fa00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_40 = x1;
    x3 = 16;
    *(void*)(x0 + 8)[0] = xzr; *(void*)(x0 + 8)[1] = x3;
    x0 = sub_30e2d0(0x100, 8, x1);
    x3 = stack_38;
    *(void*)(x3) = x0;
    w4 = *(uint64_t*)0x6e5aa0;
    if (w4 != 0) {
        x0 = sub_36bbd0(*(void*)(x3 + 0x20));
        x1 = stack_40;
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x0;
    } else {
        x1 = stack_40;
    }
    *(void*)(x3 + 0x20) = x1;
    *(void*)(x3 + 0x18) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

