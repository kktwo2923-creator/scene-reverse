// sub_3591c0 at 0x3591c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3591c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_50 = x1;
    stack_58 = x2;
    x27 = *(void*)(x0);
    x0 += 0x110;
    x0 = sub_3592e0(x0, x2, x2, x3, x4);
    sub_36c0b0(x0, stack_50, stack_58);
    x0 = sub_3592e0(stack_30, 0x48);
    x2 = stack_28;
    *(void*)(x0 + 0x30) = x2;
    x2 = stack_58;
    *(void*)(x0 + 0x38)[0] = x2; *(void*)(x0 + 0x38)[1] = x2;
    x2 = stack_60;
    x3 = stack_68;
    *(void*)(x0 + 0x20)[0] = x2; *(void*)(x0 + 0x20)[1] = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

