// sub_355d50 at 0x355d50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355d50()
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
    x3 = *(void*)(x26 + 16);
    stack_20 = x3;
    x3 = *(void*)(x28 + 0x30);
    x0 = *(void*)(x3 + 0xb8);
    sub_339430(x0, 2, *(void*)(x26 + 8));
    sub_33a620(stack_20);
    sub_339050(stack_18, 4, 2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

