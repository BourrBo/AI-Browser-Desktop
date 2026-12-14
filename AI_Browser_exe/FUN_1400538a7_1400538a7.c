// FUN_1400538a7 @ 1400538a7

undefined8 FUN_1400538a7(undefined8 param_1,longlong param_2)

{
  *(char **)(param_2 + 0x28) = "s\\open\\src\\jdk.jpackage\\share\\native\\common\\Toolbox.h";
  *(char **)(param_2 + 0x30) =
       "AtEndOfScope<class `class std::unique_ptr<class Dll,struct std::default_delete<class Dll> > __cdecl `anonymous namespace\'::loadDllWithAlteredPATH(class std::basic_string<unsigned short,struct std::char_traits<unsigned short>,class std::allocator<unsigned short> > const &)\'::`2\'::<lambda_1> >::~AtEndOfScope"
  ;
  *(undefined4 *)(param_2 + 0x38) = 0x5d;
  FUN_140016454((undefined8 *)(param_2 + 0x28),*(longlong **)(param_2 + 0x20));
  return 0;
}

