// sub_2f3490 at 0x2f3490, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f3490()
{
    __asm("mrs x0, s3_3_c4_c2_5");
    __asm("ubfx x1, x0, #0x18, #0x1");
    stack_8 = w1;
    __asm("msr pstate.0x1a, #0x1");
    __asm("dsb nsh");
    __asm("isb");
    return x0;
}

