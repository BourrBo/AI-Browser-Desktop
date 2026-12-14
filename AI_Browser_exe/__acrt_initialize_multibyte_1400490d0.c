// __acrt_initialize_multibyte @ 1400490d0

/* Library Function - Single Match
    __acrt_initialize_multibyte
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

undefined8 __acrt_initialize_multibyte(void)

{
  ulonglong in_RAX;
  __acrt_ptd *p_Var1;
  
  if (DAT_1400746bc == '\0') {
    DAT_1400746a8 = &DAT_140071d60;
    DAT_1400746b0 = &DAT_140071a20;
    DAT_1400746a0 = &DAT_140071c50;
    p_Var1 = FUN_140040128();
    in_RAX = FUN_140048da8(-3,'\x01',p_Var1,(__crt_multibyte_data **)&DAT_1400746b0);
    DAT_1400746bc = '\x01';
  }
  return CONCAT71((int7)(in_RAX >> 8),1);
}

