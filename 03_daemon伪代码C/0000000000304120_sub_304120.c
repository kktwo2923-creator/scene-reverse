// sub_304120 at 0x304120, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_304120()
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
    x0 = *(void*)(x26 + 0x18)[0]; x1 = *(void*)(x26 + 0x18)[1];
    x2 = *(void*)(x26 + 0x28);
    x3 = *(void*)(x26 + 8)[0]; x4 = *(void*)(x26 + 8)[1];
    stack_8[0] = x4; stack_8[1] = x0;
    stack_18[0] = x1; stack_18[1] = x2;
    sub_36cb20(x0, x1, x2, x3);
    x0 = stack_28;
    x1 = stack_30;
    *(void*)(x1) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

