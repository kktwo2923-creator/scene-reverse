// sub_304180 at 0x304180, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_304180()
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
    stack_40 = x30;
    stack_8 = x29;
    x2 = *(uint64_t*)0x6a6a30;
    if (x2 == 0) {
        stack_8[0] = x0; stack_8[1] = x1;
        sub_36cb70();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = &sub_304200;
        stack_28[0] = x0; stack_28[1] = x1;
        x0 = sp + 0x20;
        sub_3699f0(x0, x1, x2);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

