// sub_334820 at 0x334820, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_334820()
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
    stack_38 = x1;
    stack_40 = x0;
    x2 = *(void*)(x26 + 0x18);
    stack_30 = x2;
    w3 = *(uint64_t*)0x6e55b6;
    if (((w3 >> 0) & 1) != 0) {
        x0 = 2;
        sub_36c4a0(w0);
    }
    sub_334a20();
    x0 = sub_334b50(stack_40, stack_38, stack_30, xzr);
    if (((w0 >> 0) & 1) != 0) {
        sub_34c6a0(6);
    }
    x0 = 2;
    sub_36c4a0(w0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

