// sub_302d30 at 0x302d30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_302d30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x3 = stack_38[0]; x4 = stack_38[1];
    x5 = stack_48[0]; x6 = stack_48[1];
    x7 = x0 + 0x100;
    *(void*)(x0 + 0x100)[0] = x3; *(void*)(x0 + 0x100)[1] = x4;
    *(void*)(x0 + 0x110)[0] = x5; *(void*)(x0 + 0x110)[1] = x6;
    sub_302f50(x7, x0, xzr);
    x3 = stack_58;
    *(void*)(x3 + 0x128) = wzr;
    x4 = 0x2000000000;
    *(void*)(x3 + 0x120) = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

