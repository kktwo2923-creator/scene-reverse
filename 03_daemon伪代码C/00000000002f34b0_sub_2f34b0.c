// sub_2f34b0 at 0x2f34b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f34b0()
{
    __asm("mrs x0, s3_3_c4_c2_5");
    __asm("ubfx x1, x0, #0x18, #0x1");
    stack_8 = w1;
    return x0;
}

