// sub_362d90 at 0x362d90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_362d90()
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
    if (x1 != 0) {
        stack_40 = x1;
        stack_38 = x0;
        x0 = sub_362fc0(16, *(uint64_t*)0x6b8ae8, 1);
        x3 = stack_40;
        *(void*)(x0 + 8) = x3;
        w3 = *(uint64_t*)0x6e5aa0;
        if (w3 != 0) {
            sub_36bbd0(x0, *(void*)(x0));
            x2 = stack_38;
            *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x1;
        } else {
            x2 = stack_38;
        }
        *(void*)(x0) = x2;
    } else {
        x0 += 0xba0;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

