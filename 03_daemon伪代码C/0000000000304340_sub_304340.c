// sub_304340 at 0x304340, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_304340()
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
    x2 = *(void*)(x26 + 8)[0]; x3 = *(void*)(x26 + 8)[1];
    stack_30 = x2;
    w2 = *(void*)(x3);
    stack_10[0] = x0; stack_10[1] = x1;
    sub_36c8e0(x0, x1, x2);
    x0 = stack_20;
    x1 = stack_30;
    *(void*)(x1) = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

